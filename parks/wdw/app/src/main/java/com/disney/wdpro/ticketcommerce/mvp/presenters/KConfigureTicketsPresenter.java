package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;
import com.disney.wdpro.ticketcommerce.analytics.manager.KConfigureTicketsAnalyticsManager;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CheckoutBodyInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ResidentOfferConfigureTicketsInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarDate;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarPricing;
import com.disney.wdpro.ticketcommerce.mvp.models.DayInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.ImportantDetailsData;
import com.disney.wdpro.ticketcommerce.mvp.models.KProductListingResponse;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInfoHelper;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductKey;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketSalesContentData;
import com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate;
import com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl;
import com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarParams;
import com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarErrorDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.ConfigureTicketSelection;
import com.disney.wdpro.ticketcommerce.ui.model.ContinueButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.CurrentSelectionSubtotalItem;
import com.disney.wdpro.ticketcommerce.ui.model.DisplayAlertTitleItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderImageItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleNumberOfDaysItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantDetailsTitleItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KCalendarDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.model.PriceCell;
import com.disney.wdpro.ticketcommerce.ui.model.PriceCellMap;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerGroup;
import com.disney.wdpro.ticketcommerce.ui.model.SubtotalItem;
import com.disney.wdpro.ticketcommerce.ui.model.TaxItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.NumberOfDaysItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectTicketTypeItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeWithParksItem;
import com.disney.wdpro.ticketcommerce.util.CalendarHeaderDateHelper;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import com.disney.wdpro.ticketcommerce.util.EntitlementErrorHelper;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketcommerce.util.prices.PriceUtils;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.SectionContent;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.google.common.base.y;
import com.google.common.collect.h1;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.w2;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u009c\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 Î\u00022\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002Î\u0002B\u009d\u0001\b\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020,H\u0002¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020)H\u0002¢\u0006\u0004\b0\u0010+J\u000f\u00101\u001a\u00020)H\u0002¢\u0006\u0004\b1\u0010+J\u000f\u00102\u001a\u00020,H\u0002¢\u0006\u0004\b2\u0010.J\u000f\u00103\u001a\u00020)H\u0002¢\u0006\u0004\b3\u0010+J\u000f\u00104\u001a\u00020)H\u0002¢\u0006\u0004\b4\u0010+J\u001d\u00108\u001a\u00020,2\f\u00107\u001a\b\u0012\u0004\u0012\u00020605H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020,2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020,2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020,2\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bB\u0010AJ\u0011\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010I\u001a\u00020H2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020)2\u0006\u0010K\u001a\u00020FH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020,H\u0002¢\u0006\u0004\bN\u0010.J\u000f\u0010O\u001a\u00020,H\u0002¢\u0006\u0004\bO\u0010.J\u001b\u0010Q\u001a\u0004\u0018\u00010H2\b\u0010P\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bQ\u0010JJ\u000f\u0010R\u001a\u00020,H\u0002¢\u0006\u0004\bR\u0010.J\u000f\u0010S\u001a\u00020,H\u0002¢\u0006\u0004\bS\u0010.J\u0017\u0010V\u001a\u00020,2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020,2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bX\u0010WJ\u001b\u0010Z\u001a\u00020,2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bZ\u0010[J\u001b\u0010\\\u001a\u00020,2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\b\\\u0010[J\u000f\u0010]\u001a\u00020,H\u0002¢\u0006\u0004\b]\u0010.J\u001f\u0010b\u001a\u00020,2\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`H\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020,H\u0002¢\u0006\u0004\bd\u0010.J\u0011\u0010f\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0004\bf\u0010gJ\u0019\u0010i\u001a\u00020,2\b\u0010h\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020,H\u0002¢\u0006\u0004\bk\u0010.J\u000f\u0010l\u001a\u00020,H\u0002¢\u0006\u0004\bl\u0010.J-\u0010q\u001a\u00020,2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020m052\u000e\u0010p\u001a\n\u0012\u0004\u0012\u00020o\u0018\u000105H\u0002¢\u0006\u0004\bq\u0010rJ\u001d\u0010s\u001a\u00020H2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020m05H\u0002¢\u0006\u0004\bs\u0010tJ\u001b\u0010v\u001a\u0004\u0018\u00010H2\b\u0010u\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020)H\u0002¢\u0006\u0004\bx\u0010+J\u000f\u0010y\u001a\u00020eH\u0002¢\u0006\u0004\by\u0010gJ\u0019\u0010{\u001a\u0004\u0018\u00010z2\u0006\u0010Y\u001a\u00020HH\u0002¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u00020,H\u0002¢\u0006\u0004\b}\u0010.J$\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020m052\f\u0010~\u001a\b\u0012\u0004\u0012\u00020605H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J#\u0010\u0084\u0001\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010\u0082\u00012\u0007\u0010\u0081\u0001\u001a\u000206H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0014\u0010\u0086\u0001\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001e\u0010\u008a\u0001\u001a\u0004\u0018\u00010z2\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001f\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00012\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J%\u0010\u008f\u0001\u001a\u00020)2\b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u0081\u0001\u001a\u000206H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001a\u0010\u0091\u0001\u001a\u00020,2\u0006\u0010_\u001a\u00020^H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0019\u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u000105H\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001c\u0010\u0097\u0001\u001a\u00020H2\b\u0010\u0096\u0001\u001a\u00030\u0093\u0001H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0011\u0010\u0099\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b\u0099\u0001\u0010.J\u0011\u0010\u009a\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b\u009a\u0001\u0010.J\u0011\u0010\u009b\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b\u009b\u0001\u0010.J\u0011\u0010\u009c\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b\u009c\u0001\u0010.J\u0011\u0010\u009d\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b\u009d\u0001\u0010.J\u0011\u0010\u009e\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b\u009e\u0001\u0010.J\u001a\u0010 \u0001\u001a\u00020,2\u0007\u0010\u009f\u0001\u001a\u00020TH\u0002¢\u0006\u0005\b \u0001\u0010WJ\u0011\u0010¡\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b¡\u0001\u0010.J\u001a\u0010¢\u0001\u001a\u00020,2\u0007\u0010\u009f\u0001\u001a\u00020TH\u0002¢\u0006\u0005\b¢\u0001\u0010WJ\u0011\u0010£\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b£\u0001\u0010.J\u0011\u0010¤\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b¤\u0001\u0010.J\u0013\u0010¦\u0001\u001a\u00030¥\u0001H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001d\u0010ª\u0001\u001a\u00030¥\u00012\b\u0010©\u0001\u001a\u00030¨\u0001H\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001J\u0013\u0010¬\u0001\u001a\u00030¥\u0001H\u0002¢\u0006\u0006\b¬\u0001\u0010§\u0001J\u0013\u0010\u00ad\u0001\u001a\u00030¥\u0001H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010§\u0001J\u001b\u0010¯\u0001\u001a\u00020,2\u0007\u0010®\u0001\u001a\u00020)H\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u001c\u0010²\u0001\u001a\u00020T2\b\u0010±\u0001\u001a\u00030¨\u0001H\u0002¢\u0006\u0006\b²\u0001\u0010³\u0001J\u001b\u0010µ\u0001\u001a\u00020,2\u0007\u0010´\u0001\u001a\u00020)H\u0002¢\u0006\u0006\bµ\u0001\u0010°\u0001J\u0012\u0010¶\u0001\u001a\u00020TH\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u0011\u0010¸\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b¸\u0001\u0010.J\u001d\u0010¹\u0001\u001a\u00020,2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0005\b¹\u0001\u0010[J\u0011\u0010º\u0001\u001a\u00020)H\u0002¢\u0006\u0005\bº\u0001\u0010+J\u0011\u0010»\u0001\u001a\u00020)H\u0002¢\u0006\u0005\b»\u0001\u0010+J\u0011\u0010¼\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b¼\u0001\u0010.J\u001d\u0010½\u0001\u001a\u00020,2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0005\b½\u0001\u0010[J\u0011\u0010¾\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b¾\u0001\u0010.J\u0011\u0010¿\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b¿\u0001\u0010.J\u0013\u0010À\u0001\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0005\bÀ\u0001\u0010gJ\u001b\u0010Á\u0001\u001a\u00020,2\b\u0010h\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0005\bÁ\u0001\u0010jJ\u001c\u0010Ä\u0001\u001a\u00020,2\b\u0010Ã\u0001\u001a\u00030Â\u0001H\u0002¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u0011\u0010Æ\u0001\u001a\u00020,H\u0002¢\u0006\u0005\bÆ\u0001\u0010.J\u0011\u0010Ç\u0001\u001a\u00020,H\u0002¢\u0006\u0005\bÇ\u0001\u0010.J\u0019\u0010È\u0001\u001a\t\u0012\u0005\u0012\u00030¨\u000105H\u0002¢\u0006\u0006\bÈ\u0001\u0010\u0095\u0001J\u0011\u0010É\u0001\u001a\u00020,H\u0002¢\u0006\u0005\bÉ\u0001\u0010.J!\u0010Ë\u0001\u001a\b\u0012\u0004\u0012\u00020H052\u0007\u0010Ê\u0001\u001a\u00020TH\u0002¢\u0006\u0006\bË\u0001\u0010Ì\u0001J&\u0010Ï\u0001\u001a\u00020,2\t\u0010Í\u0001\u001a\u0004\u0018\u00010H2\t\u0010Î\u0001\u001a\u0004\u0018\u00010H¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J&\u0010Ñ\u0001\u001a\u00020,2\t\u0010Í\u0001\u001a\u0004\u0018\u00010H2\t\u0010Î\u0001\u001a\u0004\u0018\u00010H¢\u0006\u0006\bÑ\u0001\u0010Ð\u0001J\u000f\u0010Ò\u0001\u001a\u00020,¢\u0006\u0005\bÒ\u0001\u0010.J\u001c\u0010Õ\u0001\u001a\u00020,2\b\u0010Ô\u0001\u001a\u00030Ó\u0001H\u0007¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\u001c\u0010Ø\u0001\u001a\u00020,2\b\u0010Ô\u0001\u001a\u00030×\u0001H\u0007¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u000f\u0010Ú\u0001\u001a\u00020)¢\u0006\u0005\bÚ\u0001\u0010+J\u001c\u0010Ý\u0001\u001a\u00020,2\b\u0010Ü\u0001\u001a\u00030Û\u0001H\u0007¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u000f\u0010ß\u0001\u001a\u00020,¢\u0006\u0005\bß\u0001\u0010.J\u001a\u0010â\u0001\u001a\u00020,2\b\u0010á\u0001\u001a\u00030à\u0001¢\u0006\u0006\bâ\u0001\u0010ã\u0001J\u001b\u0010å\u0001\u001a\u00020,2\t\u0010ä\u0001\u001a\u0004\u0018\u00010o¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u0019\u0010è\u0001\u001a\u00020,2\u0007\u0010ç\u0001\u001a\u00020m¢\u0006\u0006\bè\u0001\u0010é\u0001J\u0019\u0010ê\u0001\u001a\u00020,2\u0007\u0010ç\u0001\u001a\u00020m¢\u0006\u0006\bê\u0001\u0010é\u0001J#\u0010ì\u0001\u001a\u00020,2\b\u0010±\u0001\u001a\u00030¨\u00012\u0007\u0010ë\u0001\u001a\u00020T¢\u0006\u0006\bì\u0001\u0010í\u0001J\u000f\u0010î\u0001\u001a\u00020,¢\u0006\u0005\bî\u0001\u0010.J\u000f\u0010ï\u0001\u001a\u00020,¢\u0006\u0005\bï\u0001\u0010.J\u001a\u0010ò\u0001\u001a\u00020,2\b\u0010ñ\u0001\u001a\u00030ð\u0001¢\u0006\u0006\bò\u0001\u0010ó\u0001J\u001c\u0010ö\u0001\u001a\u00020,2\n\u0010õ\u0001\u001a\u0005\u0018\u00010ô\u0001¢\u0006\u0006\bö\u0001\u0010÷\u0001J\u000f\u0010ø\u0001\u001a\u00020,¢\u0006\u0005\bø\u0001\u0010.J\u001c\u0010ú\u0001\u001a\u00020,2\b\u0010Ô\u0001\u001a\u00030ù\u0001H\u0007¢\u0006\u0006\bú\u0001\u0010û\u0001J\u0012\u0010ý\u0001\u001a\u00020HH\u0001¢\u0006\u0006\bü\u0001\u0010\u0087\u0001J\u000f\u0010þ\u0001\u001a\u00020,¢\u0006\u0005\bþ\u0001\u0010.J\u001a\u0010\u0080\u0002\u001a\u00020,2\t\u0010ÿ\u0001\u001a\u0004\u0018\u00010H¢\u0006\u0005\b\u0080\u0002\u0010[J\u000f\u0010\u0081\u0002\u001a\u00020,¢\u0006\u0005\b\u0081\u0002\u0010.J\u001c\u0010\u0082\u0002\u001a\u00020,2\n\u0010õ\u0001\u001a\u0005\u0018\u00010ô\u0001¢\u0006\u0006\b\u0082\u0002\u0010÷\u0001J\u000f\u0010\u0083\u0002\u001a\u00020,¢\u0006\u0005\b\u0083\u0002\u0010.J\u001a\u0010\u0085\u0002\u001a\u00020,2\t\u0010\u0084\u0002\u001a\u0004\u0018\u00010H¢\u0006\u0005\b\u0085\u0002\u0010[J\u001a\u0010\u0086\u0002\u001a\u00020,2\t\u0010\u0084\u0002\u001a\u0004\u0018\u00010H¢\u0006\u0005\b\u0086\u0002\u0010[J\u001a\u0010\u0088\u0002\u001a\u00020,2\t\u0010\u0087\u0002\u001a\u0004\u0018\u00010H¢\u0006\u0005\b\u0088\u0002\u0010[R\u0017\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0006\u0010\u0089\u0002R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010\u008a\u0002R\u0017\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\n\u0010\u008b\u0002R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u008c\u0002R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u008d\u0002R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u008e\u0002R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u008f\u0002R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u0090\u0002R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u0091\u0002R\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u0092\u0002R\u0017\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001c\u0010\u0093\u0002R\u0017\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001e\u0010\u0094\u0002R\u0017\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0010\u0095\u0002R\u0017\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\"\u0010\u0096\u0002R\u0017\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b$\u0010\u0097\u0002R\u0015\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010\u0098\u0002R\u001a\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u0099\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u009b\u0002R\u0018\u0010\u009d\u0002\u001a\u00030\u009c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001c\u0010 \u0002\u001a\u0005\u0018\u00010\u009f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0002\u0010¡\u0002R\u001b\u0010\u0081\u0001\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010¢\u0002R\u0019\u0010£\u0002\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0002\u0010¤\u0002R\u0018\u0010¥\u0002\u001a\u00030ô\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R\u001a\u0010§\u0002\u001a\u00030ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010¦\u0002R\u001a\u0010©\u0002\u001a\u00030¨\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R\u001e\u0010¬\u0002\u001a\t\u0012\u0004\u0012\u00020H0«\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0002\u0010\u00ad\u0002R\u001b\u0010®\u0002\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0002\u0010¯\u0002R\u0019\u0010°\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0002\u0010±\u0002R\u0019\u0010²\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0002\u0010±\u0002R\u0019\u0010³\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0002\u0010±\u0002R\u0019\u0010´\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0002\u0010±\u0002R\u001b\u0010Í\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010µ\u0002R\u001b\u0010Î\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010µ\u0002R\u001d\u00107\u001a\b\u0012\u0004\u0012\u000206058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b7\u0010¶\u0002R\u0019\u0010·\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0002\u0010±\u0002R\u0019\u0010¸\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0002\u0010±\u0002R\u0019\u0010¹\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0002\u0010±\u0002R\u0019\u0010º\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0002\u0010±\u0002R\u0019\u0010»\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0002\u0010±\u0002R#\u0010½\u0002\u001a\f\u0012\u0005\u0012\u00030¨\u0001\u0018\u00010¼\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0002\u0010¶\u0002R\u001b\u0010¾\u0002\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010µ\u0002R\u001b\u0010¿\u0002\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0002\u0010µ\u0002R\u001c\u0010À\u0002\u001a\u0005\u0018\u00010ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010¦\u0002R\u001b\u0010Á\u0002\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0002\u0010Â\u0002R\u0018\u0010Ê\u0001\u001a\u00030Ã\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bÄ\u0002\u0010Å\u0002R\u0016\u0010Æ\u0002\u001a\u00020)8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÆ\u0002\u0010+R\u0017\u0010È\u0002\u001a\u00020H8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÇ\u0002\u0010\u0087\u0001R\u001e\u0010É\u0002\u001a\t\u0012\u0005\u0012\u00030\u0083\u0001058BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0095\u0001R\u0017\u0010Ë\u0002\u001a\u00020H8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÊ\u0002\u0010\u0087\u0001R\u0017\u0010Í\u0002\u001a\u00020H8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÌ\u0002\u0010\u0087\u0001¨\u0006Ï\u0002"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/presenters/KConfigureTicketsPresenter;", "Lcom/disney/wdpro/ticketcommerce/mvp/presenters/TicketCommercePresenter;", "Lcom/disney/wdpro/ticketcommerce/mvp/views/KTicketConfigurationView;", "Lcom/squareup/otto/Bus;", "bus", "Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;", "ticketCommerceResourceProvider", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/ResidentOfferConfigureTicketsInteractorImpl;", "residentOfferConfigureTicketsInteractor", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor;", "configureTicketsInteractor", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ticketcommerce/TicketCommerceConfiguration;", "ticketCommerceConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/ticketsandpasses/service/util/TnPClientServicesNewRelicCrashHelper;", "crashHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;", "unifiedCheckoutSecretConfig", "Lcom/disney/wdpro/analytics/a;", "abTestingHelper", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "couchbaseResourceManager", "Lcom/disney/wdpro/ticketcommerce/ui/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commons/h;", "ticketSalesAvailability", "Lcom/disney/wdpro/ticketcommerce/mvp/presenters/delegates/calendar/CalendarDelegate;", "calendarDelegate", "Lcom/disney/wdpro/commons/j;", "commonsEnvironment", "Lcom/disney/wdpro/ticketcommerce/ui/managers/TicketModsUpgradesDataManager;", "ticketModsUpgradesDataManager", "<init>", "(Lcom/squareup/otto/Bus;Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;Lcom/disney/wdpro/ticketcommerce/mvp/interactors/ResidentOfferConfigureTicketsInteractorImpl;Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ticketcommerce/TicketCommerceConfiguration;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/ticketsandpasses/service/util/TnPClientServicesNewRelicCrashHelper;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;Lcom/disney/wdpro/analytics/a;Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;Lcom/disney/wdpro/ticketcommerce/ui/managers/GlobalResourceManager;Lcom/disney/wdpro/commons/h;Lcom/disney/wdpro/ticketcommerce/mvp/presenters/delegates/calendar/CalendarDelegate;Lcom/disney/wdpro/commons/j;Lcom/disney/wdpro/ticketcommerce/ui/managers/TicketModsUpgradesDataManager;)V", "", "needsToQueue", "()Z", "", "addDividingLine", "()V", "addNoMarginDividingLine", "addCalendarDrawer", "updateCalendarDrawer", "setImportantInformation", "hasReservationRequiredFeature", "hasShowFromPricesFeature", "", "Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;", "sellableProducts", "setBaseProduct", "(Ljava/util/List;)V", "", "throwable", "showError", "(Ljava/lang/Throwable;)V", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse;", "productListingResponse", "displayResponseInformation", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse;)V", "addProductTypes", "Lcom/disney/wdpro/ticketcommerce/ui/model/KCalendarDrawerItem;", "updateCalendarDrawerItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/KCalendarDrawerItem;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/CalendarDate;", "calendarDate", "", "getTrayDayFromPricing", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/CalendarDate;)Ljava/lang/String;", "currentCalendarDate", "isDateAvailableForPurchase", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/CalendarDate;)Z", "retrieveCalendarPrices", "updateCalendarPriceCellMap", "calendarDayDates", "getFormattedPricePerDay", "addSubtotal", "addContinueButton", "", "partyMix", "updateSubtotal", "(I)V", "updateTax", "facilityId", "setPartyMix", "(Ljava/lang/String;)V", "updatePartyMixValues", "setupCalendar", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarTitleAndDescriptionItem;", "titleItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarItem;", "calendarItem", "addCalendarView", "(Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarTitleAndDescriptionItem;Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarItem;)V", "addTicketTypeSelection", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;", "addTicketTypeWithParks", "()Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;", "ticketTypeWithParksItem", "addTicketTypes", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;)V", "addSelectTicketTypeHeader", "addSelectTicketTypeInfo", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;", "ticketTypes", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "parkItemList", "trackTicketSelectionLoadState", "(Ljava/util/List;Ljava/util/List;)V", "getTicketListString", "(Ljava/util/List;)Ljava/lang/String;", "product", "analyticsTicketTypeLabelForSellableProduct", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;)Ljava/lang/String;", "hasParkSpecificTickets", "getTicketTypeWithParksItem", "Lcom/disney/wdpro/ticketcommerce/mvp/models/CalendarPricing;", "getParkCalendarPricing", "(Ljava/lang/String;)Lcom/disney/wdpro/ticketcommerce/mvp/models/CalendarPricing;", "scrollToPartyMix", "sellableProductList", "getTicketTypes", "(Ljava/util/List;)Ljava/util/List;", "sellableProduct", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/ticketcommerce/ui/model/PricePerGroup;", "getPricesPerGroup", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;)Ljava/util/ArrayList;", "getSelectedTicketName", "()Ljava/lang/String;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductInformation;", "productInformation", "getCalendarPricing", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductInformation;)Lcom/disney/wdpro/ticketcommerce/mvp/models/CalendarPricing;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductPricing;", "getDayInformationProductPricing", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductInformation;)Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductPricing;", "isValidStepPricing", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductInformation;Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;)Z", "changeCalendarTitleView", "(Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarTitleAndDescriptionItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/model/PricePerCountItem;", "createPricePerCountItems", "()Ljava/util/List;", "pricePerCountItem", "getPricePerCountAccessibilityText", "(Lcom/disney/wdpro/ticketcommerce/ui/model/PricePerCountItem;)Ljava/lang/String;", "setSelectedTicketPricePerCount", "updateSelectedTicketPricePerCount", "setSelectedTicketTitle", "setSelectedTicketNameAndValidDate", "updateSelectedTicketNameAndValidDate", "updateSelectedTicketNameAndValidDateAccessibility", "partyMixSum", "updateCurrentSelectedTicketTitlesSection", "removeCurrentSelectionsSection", "updateContinueButton", "updateCurrentSelectionSubtotal", "addCurrentSelectionSubtotal", "Ljava/math/BigDecimal;", "calculateCurrentSelectionSubtotal", "()Ljava/math/BigDecimal;", "Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;", "partyMixItem", "getIndividualPartyMixItemTotal", "(Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;)Ljava/math/BigDecimal;", "calculateTax", "calculateSubtotal", "displayAlert", "enablePartyMixAlert", "(Z)V", "item", "calculatePartyMixOffset", "(Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;)I", "isEnable", "updatePartyMix", "calculatePartyItemsSum", "()I", "refreshScreenWithCalendarView", "addViewsBelowTicketTypeSelection", "hasTicketTypeSelected", "hasParkSelected", "refreshScreenWithoutCalendarView", "updateBasicScreen", "updateSelectedTicketAndTotal", "updateTicketTypeSelection", "updateTicketTypeWithParks", "updateTicketTypes", "Lcom/disney/wdpro/ticketcommerce/ui/model/ConfigureTicketSelection;", "configureTicketSelection", "navigateToNextScreen", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ConfigureTicketSelection;)V", "goToUnifiedCheckout", "trackCheckoutAction", "filterPartyMixItemList", "addImportantDetailsTitle", "numberOfDays", "getVisualLowestPriceMonths", "(I)Ljava/util/List;", TicketsAndPassesConstants.KEY_AFFILIATION, "productTypeId", "init", "(Ljava/lang/String;Ljava/lang/String;)V", "fetchData", "onQueueComplete", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor$KTicketSalesHeroImageEvent;", "event", "onHeroImageEvent", "(Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor$KTicketSalesHeroImageEvent;)V", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor$KTicketSalesResponseEvent;", "onTicketListingEvent", "(Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor$KTicketSalesResponseEvent;)V", "hasSeasonalPassFeature", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/CalendarInteractor$PriceCalendarResponseEvent;", "priceCalendarResponseEvent", "onCalendarResponse", "(Lcom/disney/wdpro/ticketcommerce/mvp/interactors/CalendarInteractor$PriceCalendarResponseEvent;)V", "retryFetchCalendarPrices", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/DayItem;", "dayItem", "onNumberOfDaysSelected", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/DayItem;)V", "parkItem", "onParkSelected", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;)V", "ticketTypeItem", "onTicketTypeSelected", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;)V", "onLearnMoreClicked", "value", "onItemPickerValueChanged", "(Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;I)V", "loadTicketTypeAndBelowViews", "loadNumberOfDays", "Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderTitleAndDescriptionItem;", "headerTitleAndDescriptionItem", "onSelectNumberOfDaysAnimationEnd", "(Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderTitleAndDescriptionItem;)V", "Ljava/util/Calendar;", "calendar", "onCalendarDateSelected", "(Ljava/util/Calendar;)V", "onContinueButtonSelected", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/CheckoutBodyInteractor$RelationshipProductEvent;", "onRelatedProductsResponse", "(Lcom/disney/wdpro/ticketcommerce/mvp/interactors/CheckoutBodyInteractor$RelationshipProductEvent;)V", "getProductString$ticket_commerce_ui_release", "getProductString", "onImportantDetailsSelected", DescriptionInteractorImpl.TYPE_LINK, "onLowestPricesSelected", "trackOnLowestPricesSelectedLink", "onChangedMonth", "resetFlow", "offerName", "trackBlockoutDatesApplyLink", "trackBlockoutDatesLink", "ctaText", "trackViewCalendarAction", "Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/ResidentOfferConfigureTicketsInteractorImpl;", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ticketcommerce/TicketCommerceConfiguration;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/ticketsandpasses/service/util/TnPClientServicesNewRelicCrashHelper;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;", "Lcom/disney/wdpro/analytics/a;", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "Lcom/disney/wdpro/ticketcommerce/ui/managers/GlobalResourceManager;", "Lcom/disney/wdpro/commons/h;", "Lcom/disney/wdpro/ticketcommerce/mvp/presenters/delegates/calendar/CalendarDelegate;", "Lcom/disney/wdpro/commons/j;", "Lcom/disney/wdpro/ticketcommerce/ui/managers/TicketModsUpgradesDataManager;", "Lcom/disney/wdpro/ticketcommerce/analytics/manager/KConfigureTicketsAnalyticsManager;", "analyticsManager", "Lcom/disney/wdpro/ticketcommerce/analytics/manager/KConfigureTicketsAnalyticsManager;", "Ljava/util/Locale;", "locale", "Ljava/util/Locale;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/TicketSalesContentData;", "ticketSalesContentData", "Lcom/disney/wdpro/ticketcommerce/mvp/models/TicketSalesContentData;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;", "numberOfDaysSelected", "I", "dateNow", "Ljava/util/Calendar;", "maxCalendarDate", "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;", "defaultAgeGroup", "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;", "Ljava/util/TreeSet;", "unavailableDates", "Ljava/util/TreeSet;", "parkSelected", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "hasScrolledToCalendar", "Z", "hasScrolledToPartyMix", "productResponseCompleted", "heroImageLoaded", "Ljava/lang/String;", "Ljava/util/List;", "hasStopSales", "allParksOnStopSale", "hasUnavailableProducts", "isQueued", "hasAlreadyQueued", "", "persistedPartyMixList", "persistedParkFacilityId", "persistedTicketTypeAddon", "oldDateSelected", "oldNumberOfDaysSelected", "Ljava/lang/Integer;", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/NumberOfDaysItem;", "getNumberOfDays", "()Lcom/disney/wdpro/ticketcommerce/ui/viewitems/NumberOfDaysItem;", "isPricePerDayFromPriceCellMapEmpty", "getContinueButtonText", "continueButtonText", "pricesPerGroup", "getValidDateText", "validDateText", "getCurrentSelectionsAccessibilityText", "currentSelectionsAccessibilityText", "Companion", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKConfigureTicketsPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KConfigureTicketsPresenter.kt\ncom/disney/wdpro/ticketcommerce/mvp/presenters/KConfigureTicketsPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2413:1\n1869#2,2:2414\n1869#2,2:2416\n1869#2,2:2418\n1869#2,2:2421\n774#2:2423\n865#2,2:2424\n1869#2,2:2426\n774#2:2428\n865#2,2:2429\n1869#2,2:2431\n774#2:2433\n865#2,2:2434\n774#2:2436\n865#2,2:2437\n774#2:2439\n865#2,2:2440\n295#2,2:2442\n774#2:2444\n865#2,2:2445\n1869#2,2:2447\n1869#2,2:2449\n1#3:2420\n*S KotlinDebug\n*F\n+ 1 KConfigureTicketsPresenter.kt\ncom/disney/wdpro/ticketcommerce/mvp/presenters/KConfigureTicketsPresenter\n*L\n383#1:2414,2\n395#1:2416,2\n407#1:2418,2\n1053#1:2421,2\n1247#1:2423\n1247#1:2424,2\n1264#1:2426,2\n1328#1:2428\n1328#1:2429,2\n1351#1:2431,2\n1380#1:2433\n1380#1:2434,2\n1532#1:2436\n1532#1:2437,2\n1553#1:2439\n1553#1:2440,2\n1555#1:2442,2\n2111#1:2444\n2111#1:2445,2\n2128#1:2447,2\n2238#1:2449,2\n*E\n"})
public final class KConfigureTicketsPresenter extends TicketCommercePresenter<KTicketConfigurationView> {
    private static final int DEFAULT_ITEM_SIZE = 1;
    private static final int INITIAL_PARTY_MIX_ID = 1;

    @NotNull
    private static final Set<String> INVALID_PRICE_PER_DAY_SET;
    private static final int ONE_DAY = 1;

    @NotNull
    private static final String VISUAL_PRICE_DATE_PATTERN = "MMMM yyyy";

    @NotNull
    private final com.disney.wdpro.analytics.a abTestingHelper;

    @Nullable
    private String affiliation;
    private boolean allParksOnStopSale;

    @Nullable
    private final KConfigureTicketsAnalyticsManager analyticsManager;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private CalendarDelegate calendarDelegate;

    @NotNull
    private com.disney.wdpro.commons.j commonsEnvironment;

    @NotNull
    private KConfigureTicketsInteractor configureTicketsInteractor;

    @NotNull
    private CouchbaseResourceManager couchbaseResourceManager;

    @NotNull
    private final TnPClientServicesNewRelicCrashHelper crashHelper;

    @NotNull
    private final Calendar dateNow;

    @NotNull
    private AgeGroup defaultAgeGroup;

    @NotNull
    private GlobalResourceManager globalResourceManager;
    private boolean hasAlreadyQueued;
    private boolean hasScrolledToCalendar;
    private boolean hasScrolledToPartyMix;
    private boolean hasStopSales;
    private boolean hasUnavailableProducts;
    private boolean heroImageLoaded;
    private boolean isQueued;

    @NotNull
    private final Locale locale;

    @NotNull
    private Calendar maxCalendarDate;
    private int numberOfDaysSelected;

    @Nullable
    private Calendar oldDateSelected;

    @Nullable
    private Integer oldNumberOfDaysSelected;

    @Nullable
    private ParkItem parkSelected;

    @Nullable
    private String persistedParkFacilityId;

    @Nullable
    private List<PartyMixItem> persistedPartyMixList;

    @Nullable
    private String persistedTicketTypeAddon;
    private boolean productResponseCompleted;

    @Nullable
    private String productTypeId;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final ResidentOfferConfigureTicketsInteractorImpl residentOfferConfigureTicketsInteractor;

    @Nullable
    private SellableProduct sellableProduct;

    @NotNull
    private List<? extends SellableProduct> sellableProducts;

    @NotNull
    private final TicketCommerceConfiguration ticketCommerceConfiguration;

    @NotNull
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;

    @NotNull
    private final TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    @NotNull
    private com.disney.wdpro.commons.h ticketSalesAvailability;

    @Nullable
    private TicketSalesContentData ticketSalesContentData;

    @NotNull
    private final x time;

    @NotNull
    private final TreeSet<String> unavailableDates;

    @NotNull
    private final UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig;
    private static final String TAG = KConfigureTicketsPresenter.class.getSimpleName();

    static {
        h1 h1VarZ = h1.z("Unavailable");
        Intrinsics.checkNotNullExpressionValue(h1VarZ, "of(...)");
        INVALID_PRICE_PER_DAY_SET = h1VarZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public KConfigureTicketsPresenter(@Nullable Bus bus, @NotNull TicketCommerceResourceProvider ticketCommerceResourceProvider, @NotNull ResidentOfferConfigureTicketsInteractorImpl residentOfferConfigureTicketsInteractorImpl, @NotNull KConfigureTicketsInteractor kConfigureTicketsInteractor, @Nullable com.disney.wdpro.analytics.k kVar, @NotNull x xVar, @NotNull TicketCommerceConfiguration ticketCommerceConfiguration, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, @NotNull UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, @NotNull com.disney.wdpro.analytics.a aVar2, @NotNull CouchbaseResourceManager couchbaseResourceManager, @NotNull GlobalResourceManager globalResourceManager, @NotNull com.disney.wdpro.commons.h hVar, @NotNull CalendarDelegate calendarDelegate, @NotNull com.disney.wdpro.commons.j jVar, @NotNull TicketModsUpgradesDataManager ticketModsUpgradesDataManager) {
        super(bus);
        Intrinsics.checkNotNullParameter(ticketCommerceResourceProvider, "ticketCommerceResourceProvider");
        Intrinsics.checkNotNullParameter(residentOfferConfigureTicketsInteractorImpl, "residentOfferConfigureTicketsInteractor");
        Intrinsics.checkNotNullParameter(kConfigureTicketsInteractor, "configureTicketsInteractor");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(ticketCommerceConfiguration, "ticketCommerceConfiguration");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(tnPClientServicesNewRelicCrashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(unifiedCheckoutSecretConfig, "unifiedCheckoutSecretConfig");
        Intrinsics.checkNotNullParameter(aVar2, "abTestingHelper");
        Intrinsics.checkNotNullParameter(couchbaseResourceManager, "couchbaseResourceManager");
        Intrinsics.checkNotNullParameter(globalResourceManager, "globalResourceManager");
        Intrinsics.checkNotNullParameter(hVar, "ticketSalesAvailability");
        Intrinsics.checkNotNullParameter(calendarDelegate, "calendarDelegate");
        Intrinsics.checkNotNullParameter(jVar, "commonsEnvironment");
        Intrinsics.checkNotNullParameter(ticketModsUpgradesDataManager, "ticketModsUpgradesDataManager");
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.residentOfferConfigureTicketsInteractor = residentOfferConfigureTicketsInteractorImpl;
        this.configureTicketsInteractor = kConfigureTicketsInteractor;
        this.time = xVar;
        this.ticketCommerceConfiguration = ticketCommerceConfiguration;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
        this.unifiedCheckoutSecretConfig = unifiedCheckoutSecretConfig;
        this.abTestingHelper = aVar2;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.globalResourceManager = globalResourceManager;
        this.ticketSalesAvailability = hVar;
        this.calendarDelegate = calendarDelegate;
        this.commonsEnvironment = jVar;
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.defaultAgeGroup = AgeGroup.ADULT;
        TreeSet<String> treeSetO = w2.o();
        Intrinsics.checkNotNullExpressionValue(treeSetO, "newTreeSet(...)");
        this.unavailableDates = treeSetO;
        this.sellableProducts = CollectionsKt.emptyList();
        this.allParksOnStopSale = true;
        Intrinsics.checkNotNull(kVar);
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        this.analyticsManager = new KConfigureTicketsAnalyticsManager(kVar, xVar, TrackStates.CONFIGURE_TICKETS_NUMBER_OF_DAYS_STEM, str);
        Locale locale = ticketCommerceConfiguration.getThemePark().getLocale();
        Intrinsics.checkNotNullExpressionValue(locale, "getLocale(...)");
        this.locale = locale;
        Calendar nowTrimedCalendar = CalendarUtils.getNowTrimedCalendar(xVar);
        Intrinsics.checkNotNullExpressionValue(nowTrimedCalendar, "getNowTrimedCalendar(...)");
        this.dateNow = nowTrimedCalendar;
        Calendar defaultMaxCalendarDate = CalendarUtils.getDefaultMaxCalendarDate(CalendarUtils.getNowTrimedCalendar(xVar));
        Intrinsics.checkNotNullExpressionValue(defaultMaxCalendarDate, "getDefaultMaxCalendarDate(...)");
        this.maxCalendarDate = defaultMaxCalendarDate;
    }

    private final boolean addCalendarDrawer() {
        KCalendarDrawerItem kCalendarDrawerItemUpdateCalendarDrawerItem = updateCalendarDrawerItem();
        if (kCalendarDrawerItemUpdateCalendarDrawerItem == null) {
            return false;
        }
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView == null) {
            return true;
        }
        kTicketConfigurationView.addCalendarDrawer(kCalendarDrawerItemUpdateCalendarDrawerItem);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addCalendarView(CalendarTitleAndDescriptionItem titleItem, CalendarItem calendarItem) {
        addDividingLine();
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.setCalendarTitle(titleItem);
        }
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null) {
            kTicketConfigurationView2.addCalendar(calendarItem);
        }
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        onChangedMonth(calendarDelegate != null ? calendarDelegate.getCurrentVisibleMonth() : null);
        KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView3 != null) {
            kTicketConfigurationView3.scrollToCalendarHeader();
        }
    }

    private final void addContinueButton() {
        ContinueButtonItem continueButtonItem = new ContinueButtonItem(getContinueButtonText(), true);
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.addContinueButton(continueButtonItem);
        }
    }

    private final void addCurrentSelectionSubtotal() {
        CurrentSelectionSubtotalItem currentSelectionSubtotalItem = new CurrentSelectionSubtotalItem(calculateTax(), calculateCurrentSelectionSubtotal());
        currentSelectionSubtotalItem.getSubtotal().setScale(2, 4);
        currentSelectionSubtotalItem.setContentDescription(getCurrentSelectionsAccessibilityText());
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.addCurrentSelectionSubtotal(currentSelectionSubtotalItem);
        }
    }

    private final void addDividingLine() {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.addDividingLine();
        }
    }

    private final void addImportantDetailsTitle() {
        ImportantDetailsTitleItem importantDetailsTitleItem = new ImportantDetailsTitleItem(this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.IMPORTANT_DETAILS), true);
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.addImportantDetailsTitle(importantDetailsTitleItem);
        }
    }

    private final void addNoMarginDividingLine() {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.addNoMarginDividingLine();
        }
    }

    private final void addProductTypes(KProductListingResponse productListingResponse) {
        if (productListingResponse != null) {
            setBaseProduct(this.sellableProducts);
        }
    }

    private final void addSelectTicketTypeHeader() {
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        headerTitleAndDescriptionItem.setTitle(this.couchbaseResourceManager.getSelectTicketTypeString("title"));
        headerTitleAndDescriptionItem.setDescription(this.couchbaseResourceManager.getSelectTicketTypeString("description"));
        headerTitleAndDescriptionItem.setViewType(RecyclerViewConstants.SELECT_TICKET_TYPE_TITLE_AND_DESCRIPTION);
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.addSelectTicketTypeTitleAndDescription(headerTitleAndDescriptionItem);
        }
    }

    private final void addSelectTicketTypeInfo() {
        if (this.hasStopSales || this.hasUnavailableProducts) {
            String stopSaleMessageString = this.couchbaseResourceManager.getStopSaleMessageString(CouchbaseResourceConstants.STOP_SALE_MESSAGE);
            TextItem textItem = new TextItem(stopSaleMessageString, RecyclerViewConstants.SELECT_TICKET_TYPE_INFO_ITEM);
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView != null) {
                kTicketConfigurationView.addSelectTicketTypeInfo(textItem);
            }
            KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = this.analyticsManager;
            if (kConfigureTicketsAnalyticsManager != null) {
                kConfigureTicketsAnalyticsManager.trackTicketAlertAction("", stopSaleMessageString);
            }
        }
    }

    private final void addSubtotal() {
        SubtotalItem subtotalItem = new SubtotalItem(PriceUtils.formatCurrency(BigDecimal.ZERO, this.locale), this.couchbaseResourceManager.getPriceSummaryString(CouchbaseResourceConstants.SUBTOTAL_SUBTEXT));
        subtotalItem.setVisible(true);
        subtotalItem.setContentDescription(this.ticketCommerceResourceProvider.provideAccessibilitySubtotalDisclaimerText());
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.addSubtotal(subtotalItem);
        }
    }

    private final void addTicketTypeSelection() {
        addSelectTicketTypeHeader();
        addTicketTypes(addTicketTypeWithParks());
        addSelectTicketTypeInfo();
        if (hasTicketTypeSelected() || hasParkSelected()) {
            addViewsBelowTicketTypeSelection$default(this, null, 1, null);
            return;
        }
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.removeViewsBelowTicketTypes();
        }
    }

    private final TicketTypeWithParksItem addTicketTypeWithParks() {
        Object next;
        TicketTypeWithParksItem ticketTypeWithParksItem = hasParkSpecificTickets() ? getTicketTypeWithParksItem() : null;
        boolean z = (this.numberOfDaysSelected != 1 || ticketTypeWithParksItem == null || this.allParksOnStopSale) ? false : true;
        TicketTypeWithParksItem ticketTypeWithParksItem2 = z ? ticketTypeWithParksItem : null;
        if (z && ticketTypeWithParksItem != null) {
            Iterator<T> it = ticketTypeWithParksItem.getParkItemList().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ParkItem) next).getFacilityId(), this.persistedParkFacilityId));
            ParkItem parkItem = (ParkItem) next;
            if (parkItem != null) {
                parkItem.setSelected(true);
                if (!parkItem.isEligible()) {
                    this.persistedParkFacilityId = null;
                }
            }
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView != null) {
                kTicketConfigurationView.addSelectTicketTypeWithParks(ticketTypeWithParksItem);
            }
        }
        return ticketTypeWithParksItem2;
    }

    private final void addTicketTypes(TicketTypeWithParksItem ticketTypeWithParksItem) {
        Object next;
        Object next2;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List listSorted = CollectionsKt.sorted(getTicketTypes(this.sellableProducts));
        objectRef.element = listSorted;
        Iterator it = listSorted.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((TicketTypeItem) next).getProductAddOn(), TicketCommerceConstants.TICKET_KEY));
        final TicketTypeItem ticketTypeItem = (TicketTypeItem) next;
        if (ticketTypeWithParksItem != null) {
            Iterable iterable = (Iterable) objectRef.element;
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!Intrinsics.areEqual(((TicketTypeItem) obj).getProductAddOn(), TicketCommerceConstants.TICKET_KEY)) {
                    arrayList.add(obj);
                }
            }
            objectRef.element = arrayList;
        } else {
            new Function0() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.l
                public final Object invoke() {
                    return KConfigureTicketsPresenter.addTicketTypes$lambda$2(this.a, ticketTypeItem);
                }
            };
        }
        Iterator it2 = ((Iterable) objectRef.element).iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.areEqual(((TicketTypeItem) next2).getProductAddOn(), this.persistedTicketTypeAddon));
        TicketTypeItem ticketTypeItem2 = (TicketTypeItem) next2;
        if (ticketTypeItem2 != null) {
            ticketTypeItem2.setSelected(true);
        }
        SelectTicketTypeItem selectTicketTypeItem = new SelectTicketTypeItem((List) objectRef.element);
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.addTicketTypes(selectTicketTypeItem);
        }
        for (TicketTypeItem ticketTypeItem3 : (Iterable) objectRef.element) {
            if (!ticketTypeItem3.getIsEligible()) {
                ticketTypeItem3.setSelected(false);
            }
        }
        if (((List) objectRef.element).size() == 1) {
            onTicketTypeSelected((TicketTypeItem) ((List) objectRef.element).get(0));
            ((TicketTypeItem) ((List) objectRef.element).get(0)).setSelected(((TicketTypeItem) ((List) objectRef.element).get(0)).getIsEligible());
        }
        trackTicketSelectionLoadState((List) objectRef.element, ticketTypeWithParksItem != null ? ticketTypeWithParksItem.getParkItemList() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addTicketTypes$lambda$2(KConfigureTicketsPresenter kConfigureTicketsPresenter, TicketTypeItem ticketTypeItem) {
        if (kConfigureTicketsPresenter.persistedParkFacilityId != null) {
            if (ticketTypeItem != null) {
                ticketTypeItem.setSelected(ticketTypeItem.getIsEligible());
            }
            if (ticketTypeItem == null || !ticketTypeItem.getIsEligible()) {
                kConfigureTicketsPresenter.persistedParkFacilityId = null;
            }
        }
        if (kConfigureTicketsPresenter.numberOfDaysSelected == 1 && ticketTypeItem != null) {
            ticketTypeItem.setDescription(kConfigureTicketsPresenter.configureTicketsInteractor.get1DayParkDescription());
        }
        return Unit.INSTANCE;
    }

    private final void addViewsBelowTicketTypeSelection(String facilityId) {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if ((kTicketConfigurationView != null ? kTicketConfigurationView.getImportantDetailsTitle() : null) != null) {
            updateBasicScreen(facilityId);
            return;
        }
        addImportantDetailsTitle();
        addNoMarginDividingLine();
        setPartyMix(facilityId);
        int iCalculatePartyItemsSum = calculatePartyItemsSum();
        if (iCalculatePartyItemsSum > 0) {
            updateSelectedTicketAndTotal();
            updateContinueButton(iCalculatePartyItemsSum);
        }
    }

    static /* synthetic */ void addViewsBelowTicketTypeSelection$default(KConfigureTicketsPresenter kConfigureTicketsPresenter, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        kConfigureTicketsPresenter.addViewsBelowTicketTypeSelection(str);
    }

    private final String analyticsTicketTypeLabelForSellableProduct(SellableProduct product) {
        if (product == null) {
            return null;
        }
        String analyticsTicketTypeLabelForProductAddOn = AnalyticsContextData.getAnalyticsTicketTypeLabelForProductAddOn(product.getProductKey().getAddOn());
        return analyticsTicketTypeLabelForProductAddOn == null ? product.getProductTypeName() : analyticsTicketTypeLabelForProductAddOn;
    }

    private final BigDecimal calculateCurrentSelectionSubtotal() {
        BigDecimal bigDecimalAdd = BigDecimal.ZERO;
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        List<PartyMixItem> partyMixItems = kTicketConfigurationView != null ? kTicketConfigurationView.getPartyMixItems() : null;
        if (partyMixItems != null) {
            for (PartyMixItem partyMixItem : partyMixItems) {
                BigDecimal subtotal = partyMixItem.getProductPricing().getSubtotal();
                Intrinsics.checkNotNullExpressionValue(subtotal, "getSubtotal(...)");
                KConfigureTicketsInteractor kConfigureTicketsInteractor = this.configureTicketsInteractor;
                BigDecimal bigDecimalValueOf = BigDecimal.valueOf(partyMixItem.getValue());
                Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
                bigDecimalAdd = bigDecimalAdd.add(kConfigureTicketsInteractor.getItemsPrice(subtotal, bigDecimalValueOf));
            }
        }
        Intrinsics.checkNotNull(bigDecimalAdd);
        return bigDecimalAdd;
    }

    private final int calculatePartyItemsSum() {
        BV bv = this.view;
        Intrinsics.checkNotNull(bv);
        List<PartyMixItem> partyMixItems = ((KTicketConfigurationView) bv).getPartyMixItems();
        if (partyMixItems == null) {
            partyMixItems = CollectionsKt.emptyList();
        }
        Iterator<PartyMixItem> it = partyMixItems.iterator();
        int value = 0;
        while (it.hasNext()) {
            value += it.next().getValue();
        }
        return value;
    }

    private final int calculatePartyMixOffset(PartyMixItem item) {
        BV bv = this.view;
        Intrinsics.checkNotNull(bv);
        List<PartyMixItem> partyMixItems = ((KTicketConfigurationView) bv).getPartyMixItems();
        if (partyMixItems == null) {
            partyMixItems = CollectionsKt.emptyList();
        }
        int value = 0;
        for (PartyMixItem partyMixItem : partyMixItems) {
            if (!Intrinsics.areEqual(partyMixItem, item)) {
                value += partyMixItem.getValue();
            }
        }
        return this.configureTicketsInteractor.getPartyMixerMaxValue() - value;
    }

    private final BigDecimal calculateSubtotal() {
        BigDecimal bigDecimalAdd = calculateCurrentSelectionSubtotal().add(calculateTax());
        Intrinsics.checkNotNullExpressionValue(bigDecimalAdd, "add(...)");
        return bigDecimalAdd;
    }

    private final BigDecimal calculateTax() {
        BigDecimal bigDecimalAdd = BigDecimal.ZERO;
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        List<PartyMixItem> partyMixItems = kTicketConfigurationView != null ? kTicketConfigurationView.getPartyMixItems() : null;
        if (partyMixItems != null) {
            for (PartyMixItem partyMixItem : partyMixItems) {
                BigDecimal tax = partyMixItem.getProductPricing().getTax();
                Intrinsics.checkNotNullExpressionValue(tax, "getTax(...)");
                KConfigureTicketsInteractor kConfigureTicketsInteractor = this.configureTicketsInteractor;
                BigDecimal bigDecimalValueOf = BigDecimal.valueOf(partyMixItem.getValue());
                Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
                bigDecimalAdd = bigDecimalAdd.add(kConfigureTicketsInteractor.getItemsPrice(tax, bigDecimalValueOf));
            }
        }
        Intrinsics.checkNotNull(bigDecimalAdd);
        return bigDecimalAdd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeCalendarTitleView(CalendarTitleAndDescriptionItem titleItem) {
        CalendarItem calendarItem;
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        DayItem selectedDayItem = kTicketConfigurationView != null ? kTicketConfigurationView.getSelectedDayItem() : null;
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null && (calendarItem = kTicketConfigurationView2.getCalendarItem()) != null) {
            Intrinsics.checkNotNull(selectedDayItem);
            calendarItem.setCurrentSelectedNumOfDays(selectedDayItem.getNumberOfDays());
        }
        KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView3 != null) {
            kTicketConfigurationView3.setCalendarTitle(titleItem);
        }
        retrieveCalendarPrices();
    }

    private final List<PricePerCountItem> createPricePerCountItems() {
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        List<PartyMixItem> partyMixItems = kTicketConfigurationView != null ? kTicketConfigurationView.getPartyMixItems() : null;
        if (partyMixItems == null) {
            partyMixItems = CollectionsKt.emptyList();
        }
        for (PartyMixItem partyMixItem : partyMixItems) {
            PricePerCountItem pricePerCountItem = new PricePerCountItem();
            BigDecimal subtotal = partyMixItem.getProductPricing().getSubtotal();
            pricePerCountItem.setPrice(subtotal);
            pricePerCountItem.setAgeGroup(partyMixItem.getAgeGroup());
            pricePerCountItem.setAgeGroupText(Intrinsics.areEqual(partyMixItem.getAgeGroup().name(), TicketCommerceConstants.ADULT) ? this.couchbaseResourceManager.getPriceSummaryString(CouchbaseResourceConstants.ADULT_PRICE_PER_TICKET) : this.couchbaseResourceManager.getPriceSummaryString(CouchbaseResourceConstants.CHILD_PRICE_PER_TICKET));
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(TicketCommerceConstants.TWO_DECIMALS, Arrays.copyOf(new Object[]{subtotal}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String ageGroupText = pricePerCountItem.getAgeGroupText();
            Intrinsics.checkNotNullExpressionValue(ageGroupText, "getAgeGroupText(...)");
            pricePerCountItem.setAgeGroupText(StringsKt.replace$default(ageGroupText, TicketCommerceConstants.PRICE_PER_TICKET, str, false, 4, (Object) null));
            pricePerCountItem.setCount(partyMixItem.getValue());
            pricePerCountItem.setContentDescription(getPricePerCountAccessibilityText(pricePerCountItem));
            arrayListI.add(pricePerCountItem);
        }
        return arrayListI;
    }

    private final void displayResponseInformation(KProductListingResponse productListingResponse) {
        addProductTypes(productListingResponse);
    }

    private final void enablePartyMixAlert(boolean displayAlert) {
        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager;
        String strReplace$default = StringsKt.replace$default(this.couchbaseResourceManager.getSelectPartyString(CouchbaseResourceConstants.MAX_ALLOWED_MESSAGE), TicketCommerceConstants.MAX_TICKETS_ALLOWED_VARIABLE, String.valueOf(this.configureTicketsInteractor.getPartyMixerMaxValue()), false, 4, (Object) null);
        DisplayAlertTitleItem displayAlertTitleItem = new DisplayAlertTitleItem(strReplace$default);
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.displayAlertPartyMixMaxTicket(displayAlertTitleItem, displayAlert);
        }
        if (!displayAlert || (kConfigureTicketsAnalyticsManager = this.analyticsManager) == null) {
            return;
        }
        kConfigureTicketsAnalyticsManager.trackTicketAlertAction("", strReplace$default);
    }

    private final List<PartyMixItem> filterPartyMixItemList() {
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        List<PartyMixItem> partyMixItems = kTicketConfigurationView != null ? kTicketConfigurationView.getPartyMixItems() : null;
        if (partyMixItems == null) {
            partyMixItems = CollectionsKt.emptyList();
        }
        for (PartyMixItem partyMixItem : partyMixItems) {
            if (partyMixItem.getValue() > 0) {
                arrayListI.add(partyMixItem);
            }
        }
        return arrayListI;
    }

    private final CalendarPricing getCalendarPricing(ProductInformation productInformation) {
        Object obj;
        Object next;
        CalendarDelegate calendarDelegate;
        CalendarDate startCalendarDate;
        List<CalendarPricing> pricesList;
        List<DayInformation> dayInformationList = productInformation.getDayInformationList();
        Intrinsics.checkNotNullExpressionValue(dayInformationList, "getDayInformationList(...)");
        Iterator<T> it = dayInformationList.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DayInformation) next).getDayNumber() != this.numberOfDaysSelected);
        DayInformation dayInformation = (DayInformation) next;
        if (dayInformation == null || (calendarDelegate = this.calendarDelegate) == null || (startCalendarDate = calendarDelegate.getStartCalendarDate(this.numberOfDaysSelected)) == null || (pricesList = startCalendarDate.getPricesList()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : pricesList) {
            if (((CalendarPricing) obj2).getAgeGroup() == productInformation.getAgeGroup()) {
                arrayList.add(obj2);
            }
        }
        for (Object obj3 : arrayList) {
            if (Intrinsics.areEqual(((CalendarPricing) obj3).getId(), dayInformation.getProductInstanceId())) {
                obj = obj3;
                break;
            }
        }
        return (CalendarPricing) obj;
    }

    private final String getContinueButtonText() {
        CouchbaseResourceManager couchbaseResourceManager = this.couchbaseResourceManager;
        return String.valueOf(couchbaseResourceManager != null ? couchbaseResourceManager.getTicketDetailsString(CouchbaseResourceConstants.CONTINUE_BUTTON) : null);
    }

    private final String getCurrentSelectionsAccessibilityText() {
        StringBuilder sb = new StringBuilder();
        sb.append(getSelectedTicketName());
        sb.append(this.ticketCommerceResourceProvider.provideLabelSeparator());
        if (this.configureTicketsInteractor.getIsVariablePricing(this.numberOfDaysSelected) && !hasSeasonalPassFeature()) {
            sb.append(getValidDateText());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final ProductPricing getDayInformationProductPricing(ProductInformation productInformation) {
        Object next;
        if (this.numberOfDaysSelected == 0 && hasSeasonalPassFeature()) {
            List<DayInformation> dayInformationList = productInformation.getDayInformationList();
            Intrinsics.checkNotNullExpressionValue(dayInformationList, "getDayInformationList(...)");
            DayInformation dayInformation = (DayInformation) CollectionsKt.firstOrNull(dayInformationList);
            this.numberOfDaysSelected = dayInformation != null ? dayInformation.getDayNumber() : 0;
        }
        List<DayInformation> dayInformationList2 = productInformation.getDayInformationList();
        Intrinsics.checkNotNullExpressionValue(dayInformationList2, "getDayInformationList(...)");
        Iterator<T> it = dayInformationList2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DayInformation) next).getDayNumber() != this.numberOfDaysSelected);
        DayInformation dayInformation2 = (DayInformation) next;
        if (dayInformation2 != null) {
            return dayInformation2.getNonVariableProductPricing();
        }
        return null;
    }

    private final String getFormattedPricePerDay(CalendarDate calendarDayDates) {
        Intrinsics.checkNotNull(calendarDayDates);
        if (!calendarDayDates.isAvailable()) {
            return "Unavailable";
        }
        if (calendarDayDates.isStopSale()) {
            return "StopSale";
        }
        BigDecimal lowestPricePerDay = calendarDayDates.getLowestPricePerDay();
        boolean z = false;
        if (lowestPricePerDay != null && !lowestPricePerDay.equals(calendarDayDates.getHighestPricePerDay())) {
            z = true;
        }
        BigDecimal lowestPricePerDay2 = calendarDayDates.getLowestPricePerDay();
        if (lowestPricePerDay2 != null) {
            return z ? PriceUtils.formatCurrencyWithoutDecimalsAndPlusSign(lowestPricePerDay2, this.locale) : PriceUtils.formatCurrencyWithoutDecimals(lowestPricePerDay2, this.locale);
        }
        return null;
    }

    private final BigDecimal getIndividualPartyMixItemTotal(PartyMixItem partyMixItem) {
        BigDecimal subtotal = partyMixItem.getProductPricing().getSubtotal();
        BigDecimal tax = partyMixItem.getProductPricing().getTax();
        BigDecimal bigDecimal = BigDecimal.ZERO;
        KConfigureTicketsInteractor kConfigureTicketsInteractor = this.configureTicketsInteractor;
        Intrinsics.checkNotNull(subtotal);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(partyMixItem.getValue());
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        BigDecimal itemsPrice = kConfigureTicketsInteractor.getItemsPrice(subtotal, bigDecimalValueOf);
        KConfigureTicketsInteractor kConfigureTicketsInteractor2 = this.configureTicketsInteractor;
        Intrinsics.checkNotNull(tax);
        BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(partyMixItem.getValue());
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf2, "valueOf(...)");
        BigDecimal bigDecimalAdd = bigDecimal.add(itemsPrice.add(kConfigureTicketsInteractor2.getItemsPrice(tax, bigDecimalValueOf2)));
        Intrinsics.checkNotNullExpressionValue(bigDecimalAdd, "add(...)");
        return bigDecimalAdd;
    }

    private final NumberOfDaysItem getNumberOfDays() {
        DayItem dayItem;
        HashMap mapT = t1.t();
        Intrinsics.checkNotNullExpressionValue(mapT, "newHashMap(...)");
        Iterator<ProductInformation> it = this.configureTicketsInteractor.getSellableProductInformationList().iterator();
        while (it.hasNext()) {
            for (DayInformation dayInformation : it.next().getDayInformationList()) {
                if (Pattern.compile("_\\d+_A_").matcher(dayInformation.getProductInstanceId()).find()) {
                    if (mapT.containsKey(Integer.valueOf(dayInformation.getDayNumber()))) {
                        dayItem = (DayItem) mapT.get(Integer.valueOf(dayInformation.getDayNumber()));
                    } else {
                        dayItem = new DayItem(RecyclerViewConstants.DAY_ITEM);
                        mapT.put(Integer.valueOf(dayInformation.getDayNumber()), dayItem);
                    }
                    ProductPricing productPricing = dayInformation.getProductPricing();
                    BigDecimal pricePerDay = productPricing.getPricePerDay();
                    if (dayItem != null) {
                        dayItem.setNumberOfDays(dayInformation.getDayNumber());
                    }
                    if (dayItem != null) {
                        dayItem.setVisualPrice(pricePerDay, this.locale);
                    }
                    if (dayItem != null) {
                        dayItem.setCurrentSelectionTicketName(dayInformation.getProductName());
                    }
                    if (dayItem != null) {
                        dayItem.setAgeGroup(this.defaultAgeGroup);
                    }
                    if (dayItem != null) {
                        dayItem.putAgeGroupPricing(this.defaultAgeGroup, new DayItem.AgeGroupPrice(productPricing, dayInformation.getProductInstanceId(), this.defaultAgeGroup.getStartAge()));
                    }
                    if (dayItem != null) {
                        dayItem.setShowFromPrices(this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForTicketSalesStartingPrice"), false) || hasShowFromPricesFeature());
                    }
                    if (dayItem != null) {
                        dayItem.setProductInstanceId(dayInformation.getProductInstanceId());
                    }
                }
            }
        }
        ArrayList arrayListJ = q1.j(mapT.values());
        Intrinsics.checkNotNullExpressionValue(arrayListJ, "newArrayList(...)");
        Collections.sort(arrayListJ);
        return new NumberOfDaysItem(arrayListJ);
    }

    private final CalendarPricing getParkCalendarPricing(String facilityId) {
        Object obj;
        Object next;
        ProductInformation productInformation;
        List<DayInformation> dayInformationList;
        Object next2;
        CalendarDelegate calendarDelegate;
        CalendarDate startCalendarDate;
        List<CalendarPricing> pricesList;
        List<String> featureIds;
        List<ProductInformation> productInformationList;
        Object next3;
        Iterator<T> it = this.sellableProducts.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SellableProduct) next).getProductKey().getAddOn(), TicketCommerceConstants.TICKET_KEY));
        SellableProduct sellableProduct = (SellableProduct) next;
        if (sellableProduct == null || (productInformationList = sellableProduct.getProductInformationList()) == null) {
            productInformation = null;
        } else {
            Iterator<T> it2 = productInformationList.iterator();
            do {
                if (!it2.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it2.next();
            } while (((ProductInformation) next3).getAgeGroup() != AgeGroup.ADULT);
            productInformation = (ProductInformation) next3;
        }
        if (productInformation == null || (dayInformationList = productInformation.getDayInformationList()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : dayInformationList) {
            if (((DayInformation) obj2).getDayNumber() == 1) {
                arrayList.add(obj2);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            DayInformation dayInformation = (DayInformation) next2;
            if (dayInformation != null && (featureIds = dayInformation.getFeatureIds()) != null && featureIds.contains(facilityId)) {
                break;
            }
        }
        DayInformation dayInformation2 = (DayInformation) next2;
        if (dayInformation2 == null || (calendarDelegate = this.calendarDelegate) == null || (startCalendarDate = calendarDelegate.getStartCalendarDate(this.numberOfDaysSelected)) == null || (pricesList = startCalendarDate.getPricesList()) == null) {
            return null;
        }
        for (Object obj3 : pricesList) {
            if (Intrinsics.areEqual(((CalendarPricing) obj3).getId(), dayInformation2.getProductInstanceId())) {
                obj = obj3;
                break;
            }
        }
        return (CalendarPricing) obj;
    }

    private final String getPricePerCountAccessibilityText(PricePerCountItem pricePerCountItem) {
        String accessibilityAgeGroupText;
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            String ageGroupText = pricePerCountItem.getAgeGroupText();
            Intrinsics.checkNotNullExpressionValue(ageGroupText, "getAgeGroupText(...)");
            accessibilityAgeGroupText = kTicketConfigurationView.getAccessibilityAgeGroupText(ageGroupText);
        } else {
            accessibilityAgeGroupText = null;
        }
        String strProvideCurrentSelectionPricePerCountAccessibilityText = this.ticketCommerceResourceProvider.provideCurrentSelectionPricePerCountAccessibilityText(pricePerCountItem.getCount(), accessibilityAgeGroupText, pricePerCountItem.getFormattedPrice());
        Intrinsics.checkNotNullExpressionValue(strProvideCurrentSelectionPricePerCountAccessibilityText, "provideCurrentSelectionP…untAccessibilityText(...)");
        return strProvideCurrentSelectionPricePerCountAccessibilityText;
    }

    private final List<PricePerGroup> getPricesPerGroup() {
        String ageGroupName;
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        for (ProductInformation productInformation : this.configureTicketsInteractor.getSellableProductInformationList()) {
            String currency = PriceUtils.formatCurrency(productInformation.getStartingPrice().getSubtotal(), this.locale);
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView != null) {
                AgeGroup ageGroup = productInformation.getAgeGroup();
                Intrinsics.checkNotNullExpressionValue(ageGroup, "getAgeGroup(...)");
                ageGroupName = kTicketConfigurationView.getAgeGroupName(ageGroup);
            } else {
                ageGroupName = null;
            }
            AgeGroup ageGroup2 = AgeGroup.CHILD;
            if (ageGroup2.getStartAge() == productInformation.getStartAge()) {
                this.defaultAgeGroup = ageGroup2;
            }
            PricePerGroup pricePerGroupBuild = new PricePerGroup.Builder().setFormattedPrice(currency).setStartAge(productInformation.getStartAge()).setAgeGroup(ageGroupName).build();
            Intrinsics.checkNotNullExpressionValue(pricePerGroupBuild, "build(...)");
            arrayListI.add(pricePerGroupBuild);
        }
        Collections.sort(arrayListI);
        return arrayListI;
    }

    private final String getSelectedTicketName() {
        List<ProductInformation> productInformationList;
        Object next;
        Object next2;
        ProductInformation productInformation;
        List<DayInformation> dayInformationList;
        Object next3;
        List<String> featureIds;
        List<ProductInformation> productInformationList2;
        Object next4;
        ProductKey productKey;
        SellableProduct sellableProduct = this.sellableProduct;
        if (!Intrinsics.areEqual((sellableProduct == null || (productKey = sellableProduct.getProductKey()) == null) ? null : productKey.getAddOn(), TicketCommerceConstants.TICKET_KEY) || !hasParkSpecificTickets()) {
            SellableProduct sellableProduct2 = this.sellableProduct;
            if (sellableProduct2 != null && (productInformationList = sellableProduct2.getProductInformationList()) != null) {
                Iterator<T> it = productInformationList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((ProductInformation) next).getAgeGroup() != AgeGroup.ADULT);
                ProductInformation productInformation2 = (ProductInformation) next;
                if (productInformation2 != null) {
                    List<DayInformation> dayInformationList2 = productInformation2.getDayInformationList();
                    Intrinsics.checkNotNullExpressionValue(dayInformationList2, "getDayInformationList(...)");
                    Iterator<T> it2 = dayInformationList2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (((DayInformation) next2).getDayNumber() != this.numberOfDaysSelected);
                    DayInformation dayInformation = (DayInformation) next2;
                    if (dayInformation != null) {
                        return dayInformation.getProductName();
                    }
                }
            }
            return null;
        }
        SellableProduct sellableProduct3 = this.sellableProduct;
        if (sellableProduct3 == null || (productInformationList2 = sellableProduct3.getProductInformationList()) == null) {
            productInformation = null;
        } else {
            Iterator<T> it3 = productInformationList2.iterator();
            do {
                if (!it3.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it3.next();
            } while (((ProductInformation) next4).getAgeGroup() != AgeGroup.ADULT);
            productInformation = (ProductInformation) next4;
        }
        if (productInformation != null && (dayInformationList = productInformation.getDayInformationList()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : dayInformationList) {
                if (((DayInformation) obj).getDayNumber() == 1) {
                    arrayList.add(obj);
                }
            }
            Iterator it4 = arrayList.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it4.next();
                DayInformation dayInformation2 = (DayInformation) next3;
                if (dayInformation2 != null && (featureIds = dayInformation2.getFeatureIds()) != null) {
                    ParkItem parkItem = this.parkSelected;
                    if (featureIds.contains(parkItem != null ? parkItem.getFacilityId() : null)) {
                        break;
                    }
                }
            }
            DayInformation dayInformation3 = (DayInformation) next3;
            if (dayInformation3 != null) {
                return dayInformation3.getProductName();
            }
        }
        return null;
    }

    private final String getTicketListString(List<TicketTypeItem> ticketTypes) {
        return CollectionsKt.joinToString$default(ticketTypes, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.m
            public final Object invoke(Object obj) {
                return KConfigureTicketsPresenter.getTicketListString$lambda$0((TicketTypeItem) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getTicketListString$lambda$0(TicketTypeItem ticketTypeItem) {
        Intrinsics.checkNotNullParameter(ticketTypeItem, "item");
        String analyticsTicketTypeLabelForProductAddOn = AnalyticsContextData.getAnalyticsTicketTypeLabelForProductAddOn(ticketTypeItem.getProductAddOn());
        if (analyticsTicketTypeLabelForProductAddOn != null) {
            return analyticsTicketTypeLabelForProductAddOn;
        }
        String title = ticketTypeItem.getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        return title;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    private final TicketTypeWithParksItem getTicketTypeWithParksItem() {
        Object next;
        String productTypeName;
        boolean z;
        ProductPricing productPricing;
        KConfigureTicketsInteractor kConfigureTicketsInteractor = this.configureTicketsInteractor;
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        List<ParkItem> parksFromResponse = kConfigureTicketsInteractor.getParksFromResponse(calendarDelegate != null ? calendarDelegate.getCurrentCalendar() : null);
        String str = this.configureTicketsInteractor.get1DayParkDescription();
        Iterator<T> it = this.sellableProducts.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SellableProduct) next).getProductKey().getAddOn(), TicketCommerceConstants.TICKET_KEY));
        SellableProduct sellableProduct = (SellableProduct) next;
        if (sellableProduct == null || (productTypeName = sellableProduct.getProductTypeName()) == null) {
            productTypeName = "";
        }
        TicketTypeWithParksItem ticketTypeWithParksItem = new TicketTypeWithParksItem(RecyclerViewConstants.SELECT_TICKET_TYPE_WITH_PARKS_ITEM, productTypeName, str, parksFromResponse);
        this.allParksOnStopSale = true;
        for (ParkItem parkItem : parksFromResponse) {
            String facilityId = parkItem.getFacilityId();
            Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
            CalendarPricing parkCalendarPricing = getParkCalendarPricing(facilityId);
            if (parkCalendarPricing != null ? parkCalendarPricing.isStopSale() : false) {
                z = true;
            } else if ((parkCalendarPricing != null ? parkCalendarPricing.getProductPricing() : null) == null) {
                z = true;
            } else {
                z = false;
            }
            boolean zIsAvailable = parkCalendarPricing != null ? parkCalendarPricing.isAvailable() : false;
            boolean zIsEnabled = parkCalendarPricing != null ? parkCalendarPricing.isEnabled() : false;
            parkItem.setEligible(!z && zIsAvailable && zIsEnabled);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(TicketCommerceConstants.TWO_DECIMALS, Arrays.copyOf(new Object[]{(parkCalendarPricing == null || (productPricing = parkCalendarPricing.getProductPricing()) == null) ? null : productPricing.getSubtotal()}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            parkItem.setPrice(str2);
            parkItem.setUnavailableText(this.couchbaseResourceManager.getUnavailableString(CouchbaseResourceConstants.UNAVAILABLE));
            if (parkItem.isEligible()) {
                this.allParksOnStopSale = false;
            }
            if (z) {
                this.hasStopSales = true;
            }
            if (!zIsAvailable || !zIsEnabled) {
                this.hasUnavailableProducts = true;
            }
        }
        return ticketTypeWithParksItem;
    }

    private final List<TicketTypeItem> getTicketTypes(List<? extends SellableProduct> sellableProductList) {
        BigDecimal subtotal;
        Object next;
        ProductPricing price;
        String ageGroup;
        KTicketConfigurationView kTicketConfigurationView;
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        for (SellableProduct sellableProduct : sellableProductList) {
            if (this.configureTicketsInteractor.isResidentOffersEnabled() || !sellableProduct.getProductIsSpecialOffer()) {
                ArrayList<PricePerGroup> pricesPerGroup = getPricesPerGroup(sellableProduct);
                Iterator<T> it = pricesPerGroup.iterator();
                do {
                    subtotal = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ageGroup = ((PricePerGroup) next).getAgeGroup();
                    kTicketConfigurationView = (KTicketConfigurationView) this.view;
                } while (!Intrinsics.areEqual(ageGroup, kTicketConfigurationView != null ? kTicketConfigurationView.getAgeGroupName(AgeGroup.ADULT) : null));
                PricePerGroup pricePerGroup = (PricePerGroup) next;
                boolean isStopSale = pricePerGroup != null ? pricePerGroup.getIsStopSale() : false;
                boolean zIsAvailable = pricePerGroup != null ? pricePerGroup.isAvailable() : false;
                boolean zIsEnabled = pricePerGroup != null ? pricePerGroup.isEnabled() : false;
                boolean z = !isStopSale && zIsAvailable && zIsEnabled;
                if (pricePerGroup != null ? pricePerGroup.getIsProductOffered() : false) {
                    if (isStopSale) {
                        this.hasStopSales = true;
                    }
                    if (!zIsAvailable || !zIsEnabled) {
                        this.hasUnavailableProducts = true;
                    }
                    TicketTypeItem.Builder builder = new TicketTypeItem.Builder(sellableProduct.getProductTypeId(), sellableProduct.getProductTypeName());
                    if (this.configureTicketsInteractor.isResidentOffersEnabled()) {
                        builder.setTicketDaysText(sellableProduct.getProductTicketDaysText());
                        builder.setAffiliationSubtitle(sellableProduct.getAffiliationSubtitle());
                    }
                    builder.setVariablePricing(sellableProduct.getProductIsVariablePricing());
                    builder.setAffiliationName(sellableProduct.getAffiliationName());
                    builder.setDescription(sellableProduct.getProductListDescription());
                    builder.setGeneralDynamicDescription(sellableProduct.getGeneralDynamicDescription());
                    builder.setImage(sellableProduct.getImageUrl());
                    if (pricePerGroup != null && (price = pricePerGroup.getPrice()) != null) {
                        subtotal = price.getSubtotal();
                    }
                    builder.setAdultPrice(subtotal);
                    builder.setEligible(z);
                    builder.setBlockoutDate(sellableProduct.getBlockoutDate());
                    CollectionsKt.sort(pricesPerGroup);
                    builder.setPricesPerGroup(pricesPerGroup);
                    builder.setProductAddOn(sellableProduct.getProductKey().getAddOn());
                    builder.setAdmissionBenefits(sellableProduct.getproductListBenefits());
                    builder.setByTicketText(this.couchbaseResourceManager.getSelectTicketTypeString(CouchbaseResourceConstants.PER_TICKET));
                    builder.setUnavailableText(this.couchbaseResourceManager.getUnavailableString(CouchbaseResourceConstants.UNAVAILABLE));
                    arrayListI.add(builder.build());
                }
            }
        }
        return arrayListI;
    }

    private final String getTrayDayFromPricing(CalendarDate calendarDate) {
        String selectDateString = this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TRAY_ONE_DAY_FROM_PRICING);
        if (selectDateString.length() > 0) {
            StringBuilder sb = new StringBuilder();
            selectDateString.charAt(0);
            sb.append((Object) String.valueOf(this.numberOfDaysSelected));
            String strSubstring = selectDateString.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            selectDateString = sb.toString();
        }
        String string = calendarDate.getLowestPricePerDay().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace$default = StringsKt.replace$default(selectDateString, TicketCommerceConstants.FROM_PRICE_LOW, string, false, 4, (Object) null);
        String priceAddComma = PriceUtils.formatPriceAddComma(calendarDate.getHighestPricePerDay().toString());
        Intrinsics.checkNotNullExpressionValue(priceAddComma, "formatPriceAddComma(...)");
        return StringsKt.replace$default(strReplace$default, TicketCommerceConstants.FROM_PRICE_HIGH, priceAddComma, false, 4, (Object) null);
    }

    private final String getValidDateText() {
        DayItem selectedDayItem;
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        Intrinsics.checkNotNull(calendarDelegate);
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        DayItem selectedDayItem2 = kTicketConfigurationView != null ? kTicketConfigurationView.getSelectedDayItem() : null;
        KConfigureTicketsInteractor kConfigureTicketsInteractor = this.configureTicketsInteractor;
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        String validDateTextCalendar = calendarDelegate.getValidDateTextCalendar(selectedDayItem2, KConfigureTicketsInteractor.getProductInstanceId$default(kConfigureTicketsInteractor, (kTicketConfigurationView2 == null || (selectedDayItem = kTicketConfigurationView2.getSelectedDayItem()) == null) ? null : Integer.valueOf(selectedDayItem.getNumberOfDays()), null, 2, null));
        Intrinsics.checkNotNullExpressionValue(validDateTextCalendar, "getValidDateTextCalendar(...)");
        return validDateTextCalendar;
    }

    private final List<String> getVisualLowestPriceMonths(int numberOfDays) {
        List<String> lowestPriceMonths = this.configureTicketsInteractor.getLowestPriceMonths(numberOfDays);
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        Locale displayLocale = CalendarHeaderDateHelper.getDisplayLocale(this.remoteConfiguration, this.appVersionUtils);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(VISUAL_PRICE_DATE_PATTERN, displayLocale);
        if (!com.disney.wdpro.commons.utils.d.a(lowestPriceMonths)) {
            Intrinsics.checkNotNull(lowestPriceMonths);
            Iterator<String> it = lowestPriceMonths.iterator();
            while (it.hasNext()) {
                try {
                    String str = simpleDateFormat2.format(simpleDateFormat.parse(it.next()));
                    if (!arrayListI.contains(str)) {
                        Intrinsics.checkNotNull(str);
                        arrayListI.add(str);
                    }
                } catch (ParseException unused) {
                }
            }
        }
        return arrayListI;
    }

    private final void goToUnifiedCheckout() {
        TicketOrder ticketOrderCreateTicketOrderForUnifiedCheckout = this.configureTicketsInteractor.createTicketOrderForUnifiedCheckout();
        if (ticketOrderCreateTicketOrderForUnifiedCheckout == null) {
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView != null) {
                kTicketConfigurationView.showErrorBanner(new Throwable(EntitlementErrorHelper.MISSING_CHECKOUT_BODY_ERROR_MESSAGE));
                return;
            }
            return;
        }
        trackCheckoutAction();
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null) {
            kTicketConfigurationView2.navigateToConfirmPurchaseScreen(ticketOrderCreateTicketOrderForUnifiedCheckout);
        }
    }

    private final boolean hasParkSelected() {
        ParkItem selectedParkItem;
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        return (kTicketConfigurationView == null || (selectedParkItem = kTicketConfigurationView.getSelectedParkItem()) == null || !selectedParkItem.isSelected() || !selectedParkItem.isEligible() || hasTicketTypeSelected()) ? false : true;
    }

    private final boolean hasParkSpecificTickets() {
        Object obj;
        Object next;
        ProductInformation productInformation;
        List<DayInformation> dayInformationList;
        List<String> featureIds;
        List<ProductInformation> productInformationList;
        Object next2;
        Iterator<T> it = this.sellableProducts.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SellableProduct) next).getProductKey().getAddOn(), TicketCommerceConstants.TICKET_KEY));
        SellableProduct sellableProduct = (SellableProduct) next;
        if (sellableProduct == null || (productInformationList = sellableProduct.getProductInformationList()) == null) {
            productInformation = null;
        } else {
            Iterator<T> it2 = productInformationList.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (((ProductInformation) next2).getAgeGroup() != AgeGroup.ADULT);
            productInformation = (ProductInformation) next2;
        }
        if (productInformation != null && (dayInformationList = productInformation.getDayInformationList()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : dayInformationList) {
                if (((DayInformation) obj2).getDayNumber() == this.numberOfDaysSelected) {
                    arrayList.add(obj2);
                }
            }
            for (Object obj3 : arrayList) {
                DayInformation dayInformation = (DayInformation) obj3;
                if (dayInformation != null && (featureIds = dayInformation.getFeatureIds()) != null && featureIds.contains(TicketCommerceConstants.PARK_SPECIFIC_TICKET)) {
                    obj = obj3;
                    break;
                }
            }
            obj = (DayInformation) obj;
        }
        return obj != null;
    }

    private final boolean hasReservationRequiredFeature() {
        List<DayInformation> dayInformationList;
        DayInformation dayInformation;
        Iterator<T> it = this.sellableProducts.iterator();
        boolean z = false;
        while (it.hasNext()) {
            ProductInformation productInformation = ((SellableProduct) it.next()).getProductInformationList().get(0);
            if (productInformation != null && (dayInformationList = productInformation.getDayInformationList()) != null && (dayInformation = dayInformationList.get(0)) != null && dayInformation.getFeatureIds().contains(TicketCommerceConstants.RESERVATION_REQUIRED_FEATURE)) {
                z = true;
            }
        }
        return z;
    }

    private final boolean hasShowFromPricesFeature() {
        List<DayInformation> dayInformationList;
        DayInformation dayInformation;
        Iterator<T> it = this.sellableProducts.iterator();
        boolean z = false;
        while (it.hasNext()) {
            ProductInformation productInformation = ((SellableProduct) it.next()).getProductInformationList().get(0);
            if (productInformation != null && (dayInformationList = productInformation.getDayInformationList()) != null && (dayInformation = dayInformationList.get(0)) != null && dayInformation.getFeatureIds().contains(TicketCommerceConstants.SHOW_FROM_PRICES_FEATURE)) {
                z = true;
            }
        }
        return z;
    }

    private final boolean hasTicketTypeSelected() {
        SelectTicketTypeItem ticketTypes;
        List<TicketTypeItem> ticketTypeItemList;
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        Object obj = null;
        if (kTicketConfigurationView != null && (ticketTypes = kTicketConfigurationView.getTicketTypes()) != null && (ticketTypeItemList = ticketTypes.getTicketTypeItemList()) != null) {
            for (Object obj2 : ticketTypeItemList) {
                if (((TicketTypeItem) obj2).getIsSelected()) {
                    obj = obj2;
                    break;
                }
            }
            obj = (TicketTypeItem) obj;
        }
        return obj != null;
    }

    private final boolean isDateAvailableForPurchase(CalendarDate currentCalendarDate) {
        KTicketConfigurationView kTicketConfigurationView;
        CalendarItem calendarItem;
        PriceCellMap priceCellMap;
        CalendarItem calendarItem2;
        PriceCellMap priceCellMap2;
        CalendarItem calendarItem3;
        PriceCellMap priceCellMap3;
        CalendarItem calendarItem4;
        CalendarItem calendarItem5;
        PriceCellMap priceCellMap4;
        CalendarItem calendarItem6;
        PriceCellMap priceCellMap5;
        this.unavailableDates.clear();
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null && (calendarItem6 = kTicketConfigurationView2.getCalendarItem()) != null && (priceCellMap5 = calendarItem6.getPriceCellMap()) != null) {
            priceCellMap5.clearPriceCellMapHighlighted();
        }
        if (!this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForTicketsBlockoutDates"), false)) {
            return true;
        }
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        if (calendarDelegate != null) {
            BV bv = this.view;
            Intrinsics.checkNotNull(bv);
            DayItem selectedDayItem = ((KTicketConfigurationView) bv).getSelectedDayItem();
            Intrinsics.checkNotNull(selectedDayItem);
            calendarDelegate.getCalendarDatesMapForNumberOfDays(selectedDayItem.getNumberOfDays());
        }
        int numDaysBetween = CalendarUtils.getNumDaysBetween(currentCalendarDate.getEndDate() != null ? currentCalendarDate.getEndDate() : currentCalendarDate.getStartDate(), currentCalendarDate.getStartDate());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CalendarUtils.DATE_FORMAT);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(currentCalendarDate.getStartDate());
        KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView3 != null && (calendarItem5 = kTicketConfigurationView3.getCalendarItem()) != null && (priceCellMap4 = calendarItem5.getPriceCellMap()) != null) {
            priceCellMap4.setDateHighlighted(calendar, 0);
        }
        calendar.add(5, 1);
        boolean z = true;
        int i = 0;
        while (i < numDaysBetween) {
            KTicketConfigurationView kTicketConfigurationView4 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView4 != null && (calendarItem4 = kTicketConfigurationView4.getCalendarItem()) != null) {
                calendarItem4.setChangedMonth(true);
            }
            KTicketConfigurationView kTicketConfigurationView5 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView5 != null && (calendarItem3 = kTicketConfigurationView5.getCalendarItem()) != null && (priceCellMap3 = calendarItem3.getPriceCellMap()) != null) {
                priceCellMap3.setDateHighlighted(calendar, i == numDaysBetween + (-1) ? 2 : 1);
            }
            KTicketConfigurationView kTicketConfigurationView6 = (KTicketConfigurationView) this.view;
            if (((kTicketConfigurationView6 == null || (calendarItem2 = kTicketConfigurationView6.getCalendarItem()) == null || (priceCellMap2 = calendarItem2.getPriceCellMap()) == null) ? null : priceCellMap2.get(calendar)) == null && (kTicketConfigurationView = (KTicketConfigurationView) this.view) != null && (calendarItem = kTicketConfigurationView.getCalendarItem()) != null && (priceCellMap = calendarItem.getPriceCellMap()) != null) {
                priceCellMap.put(calendar.getTime(), new PriceCell(calendar.getTime(), t1.t(), BigDecimal.ZERO, "NO_PRICE_DATE", false));
            }
            if (!calendar.after(this.maxCalendarDate)) {
                BV bv2 = this.view;
                Intrinsics.checkNotNull(bv2);
                CalendarItem calendarItem7 = ((KTicketConfigurationView) bv2).getCalendarItem();
                Intrinsics.checkNotNull(calendarItem7);
                if (calendarItem7.getPriceCellMap().get(calendar) != null) {
                    Set<String> set = INVALID_PRICE_PER_DAY_SET;
                    BV bv3 = this.view;
                    Intrinsics.checkNotNull(bv3);
                    CalendarItem calendarItem8 = ((KTicketConfigurationView) bv3).getCalendarItem();
                    Intrinsics.checkNotNull(calendarItem8);
                    if (set.contains(calendarItem8.getPriceCellMap().get(calendar).getFormattedPricePerDay())) {
                        this.unavailableDates.add(simpleDateFormat.format(calendar.getTime()));
                        z = false;
                    }
                }
            }
            calendar.add(5, 1);
            i++;
        }
        if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForPartialBlockoutAndroid"), false)) {
            Integer asInt = RemoteConfigurationKt.getAsInt(this.remoteConfiguration, "mobileTicketPartialBlockoutThreshold");
            if ((asInt != null ? asInt.intValue() : 0) > 0 && numDaysBetween > 0) {
                int i2 = numDaysBetween + 1;
                int size = i2 - this.unavailableDates.size();
                BV bv4 = this.view;
                Intrinsics.checkNotNull(bv4);
                DayItem selectedDayItem2 = ((KTicketConfigurationView) bv4).getSelectedDayItem();
                Intrinsics.checkNotNull(selectedDayItem2);
                int numberOfDays = selectedDayItem2.getNumberOfDays();
                Integer asInt2 = RemoteConfigurationKt.getAsInt(this.remoteConfiguration, "mobileTicketPartialBlockoutThreshold");
                return size >= Math.max(i2 - (asInt2 != null ? asInt2.intValue() : 0), numberOfDays);
            }
        }
        return z;
    }

    private final boolean isPricePerDayFromPriceCellMapEmpty() {
        BV bv = this.view;
        Intrinsics.checkNotNull(bv);
        CalendarItem calendarItem = ((KTicketConfigurationView) bv).getCalendarItem();
        Intrinsics.checkNotNull(calendarItem);
        PriceCellMap priceCellMap = calendarItem.getPriceCellMap();
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        Intrinsics.checkNotNull(calendarDelegate);
        return !priceCellMap.containsKey(calendarDelegate.getCurrentCalendar());
    }

    private final boolean isValidStepPricing(ProductInformation productInformation, SellableProduct sellableProduct) {
        return (productInformation.getUpsellPrice() == null || y.b(sellableProduct.getProductKey().getAddOn())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToNextScreen(ConfigureTicketSelection configureTicketSelection) {
        if (this.residentOfferConfigureTicketsInteractor.isResidentOffersEnabled()) {
            this.configureTicketsInteractor.setConfigureTicketSelection(configureTicketSelection);
            ArrayList arrayListI = q1.i();
            Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
            Iterator<PartyMixItem> it = configureTicketSelection.getPartyMixItemList().iterator();
            while (it.hasNext()) {
                String productInstanceId = it.next().getProductInstanceId();
                Intrinsics.checkNotNullExpressionValue(productInstanceId, "getProductInstanceId(...)");
                arrayListI.add(productInstanceId);
            }
            goToUnifiedCheckout();
        }
    }

    private final boolean needsToQueue() {
        return (!this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForTicketSalesWaitingRoom"), false) || y.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "ticketSalesWaitingRoomId")) || this.hasAlreadyQueued) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onChangedMonth$lambda$0(KConfigureTicketsPresenter kConfigureTicketsPresenter) {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) kConfigureTicketsPresenter.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.updateCalendar();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshScreenWithCalendarView() {
        ParkItem selectedParkItem;
        this.hasStopSales = false;
        this.hasUnavailableProducts = false;
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        String facilityId = null;
        if ((kTicketConfigurationView != null ? kTicketConfigurationView.getCalendarDrawerItem() : null) == null) {
            if (addCalendarDrawer()) {
                addNoMarginDividingLine();
                addTicketTypeSelection();
                return;
            }
            return;
        }
        if (updateCalendarDrawer()) {
            updateTicketTypeSelection();
            if (!hasTicketTypeSelected() && !hasParkSelected()) {
                KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView2 != null) {
                    kTicketConfigurationView2.removeViewsBelowTicketTypes();
                    return;
                }
                return;
            }
            KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView3 != null && (selectedParkItem = kTicketConfigurationView3.getSelectedParkItem()) != null) {
                facilityId = selectedParkItem.getFacilityId();
            }
            addViewsBelowTicketTypeSelection(facilityId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshScreenWithoutCalendarView() {
        List<PartyMixItem> partyMixItems;
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView == null || (partyMixItems = kTicketConfigurationView.getPartyMixItems()) == null || !partyMixItems.isEmpty()) {
            updateBasicScreen$default(this, null, 1, null);
            return;
        }
        addNoMarginDividingLine();
        setPartyMix$default(this, null, 1, null);
        if (calculatePartyItemsSum() > 0) {
            updateSelectedTicketAndTotal();
            updateContinueButton(calculatePartyItemsSum());
        }
        addNoMarginDividingLine();
    }

    private final void removeCurrentSelectionsSection() {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.removeLastNoMarginDividingLine();
        }
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null) {
            kTicketConfigurationView2.removeCurrentSelectedTitle();
        }
        KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView3 != null) {
            kTicketConfigurationView3.removeSelectedTicketNameAndValidDate();
        }
        updateSelectedTicketNameAndValidDateAccessibility();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0096  */
    /* JADX WARN: Code duplicated, block: B:17:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:20:0x00ae  */
    private final void retrieveCalendarPrices() {
        KTicketConfigurationView kTicketConfigurationView;
        KTicketConfigurationView kTicketConfigurationView2;
        BV bv = this.view;
        Intrinsics.checkNotNull(bv);
        DayItem selectedDayItem = ((KTicketConfigurationView) bv).getSelectedDayItem();
        Intrinsics.checkNotNull(selectedDayItem);
        int numberOfDays = selectedDayItem.getNumberOfDays();
        updateCalendarPriceCellMap();
        BV bv2 = this.view;
        Intrinsics.checkNotNull(bv2);
        CalendarItem calendarItem = ((KTicketConfigurationView) bv2).getCalendarItem();
        Intrinsics.checkNotNull(calendarItem);
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        Intrinsics.checkNotNull(calendarDelegate);
        if (!calendarItem.isMonthLoaded(numberOfDays, calendarDelegate.getCurrentVisibleMonth().getTime())) {
            CalendarDelegate calendarDelegate2 = this.calendarDelegate;
            Intrinsics.checkNotNull(calendarDelegate2);
            if (!calendarItem.isMonthLoading(numberOfDays, calendarDelegate2.getCurrentVisibleMonth().getTime())) {
                CalendarDelegate calendarDelegate3 = this.calendarDelegate;
                Intrinsics.checkNotNull(calendarDelegate3);
                onChangedMonth(calendarDelegate3.getCurrentVisibleMonth());
                return;
            }
        }
        if (calendarItem.getSelectedDate() != null) {
            CalendarDelegate calendarDelegate4 = this.calendarDelegate;
            Intrinsics.checkNotNull(calendarDelegate4);
            if (calendarDelegate4.getCurrentCalendar() != null) {
                String formattedPricePerDay = calendarItem.getPriceCellMap().get(this.calendarDelegate.getCurrentCalendar()).getFormattedPricePerDay();
                Intrinsics.checkNotNullExpressionValue(formattedPricePerDay, "getFormattedPricePerDay(...)");
                if (StringsKt.contains$default("StopSale", formattedPricePerDay, false, 2, (Object) null)) {
                    calendarItem.setClearSelection(true);
                    this.calendarDelegate.clearCurrentCalendar();
                    kTicketConfigurationView = (KTicketConfigurationView) this.view;
                    if (kTicketConfigurationView != null) {
                        kTicketConfigurationView.removeViewsBelowCalendar();
                    }
                    kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
                    if (kTicketConfigurationView2 != null) {
                        kTicketConfigurationView2.removeCalendarErrorDrawer();
                    }
                } else {
                    CalendarDelegate calendarDelegate5 = this.calendarDelegate;
                    Intrinsics.checkNotNull(calendarDelegate5);
                    onCalendarDateSelected(calendarDelegate5.getCurrentCalendar());
                }
            } else {
                calendarItem.setClearSelection(true);
                this.calendarDelegate.clearCurrentCalendar();
                kTicketConfigurationView = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView != null) {
                    kTicketConfigurationView.removeViewsBelowCalendar();
                }
                kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView2 != null) {
                    kTicketConfigurationView2.removeCalendarErrorDrawer();
                }
            }
        } else {
            calendarItem.setClearSelection(true);
            this.calendarDelegate.clearCurrentCalendar();
            kTicketConfigurationView = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView != null) {
                kTicketConfigurationView.removeViewsBelowCalendar();
            }
            kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView2 != null) {
                kTicketConfigurationView2.removeCalendarErrorDrawer();
            }
        }
        KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView3 != null) {
            kTicketConfigurationView3.updateCalendar();
        }
    }

    private final void scrollToPartyMix() {
        SelectTicketTypeItem selectTicketType;
        List<TicketTypeItem> ticketTypeItemList;
        KTicketConfigurationView kTicketConfigurationView;
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 == null || (selectTicketType = kTicketConfigurationView2.getSelectTicketType()) == null || (ticketTypeItemList = selectTicketType.getTicketTypeItemList()) == null || ticketTypeItemList.size() <= 1 || (kTicketConfigurationView = (KTicketConfigurationView) this.view) == null) {
            return;
        }
        kTicketConfigurationView.scrollToPartyMix();
    }

    private final void setBaseProduct(List<? extends SellableProduct> sellableProducts) {
        SellableProduct sellableProduct = sellableProducts.get(0);
        this.sellableProduct = sellableProduct;
        this.configureTicketsInteractor.setSellableProduct(sellableProduct);
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        SellableProduct sellableProduct2 = this.sellableProduct;
        BV bv = this.view;
        Intrinsics.checkNotNull(bv);
        calendarDelegate.init(sellableProduct2, ((KTicketConfigurationView) bv).getKeepGuestSelection());
        if (hasSeasonalPassFeature()) {
            loadTicketTypeAndBelowViews();
        } else {
            loadNumberOfDays();
        }
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.showHeader();
        }
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null) {
            kTicketConfigurationView2.setScreenTitle();
        }
    }

    private final void setImportantInformation() {
        List<ProductInformation> productInformationList;
        ProductInformation productInformation;
        List<DayInformation> dayInformationList;
        DayInformation dayInformation;
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            String importantInfoAlert = this.couchbaseResourceManager.getImportantInfoAlert("icon");
            String importantInfoAlert2 = this.couchbaseResourceManager.getImportantInfoAlert("title");
            String importantInfoAlert3 = this.couchbaseResourceManager.getImportantInfoAlert("description");
            String importantInfoAlert4 = this.couchbaseResourceManager.getImportantInfoAlert("buttonText");
            String importantInfoAlert5 = this.globalResourceManager.isCmeReservationAvailabilityCalendarEnabled() ? this.couchbaseResourceManager.getImportantInfoAlert("buttonUrl") : this.couchbaseResourceManager.getImportantInfoAlert(CouchbaseResourceConstants.INFO_DEEP_LINK);
            String webBaseUrl = this.commonsEnvironment.getWebBaseUrl();
            SellableProduct sellableProduct = this.sellableProduct;
            kTicketConfigurationView.setImportantInformation(new ImportantInformationSectionItem(importantInfoAlert, importantInfoAlert2, importantInfoAlert3, importantInfoAlert4, importantInfoAlert5, webBaseUrl, (sellableProduct == null || (productInformationList = sellableProduct.getProductInformationList()) == null || (productInformation = (ProductInformation) CollectionsKt.firstOrNull(productInformationList)) == null || (dayInformationList = productInformation.getDayInformationList()) == null || (dayInformation = (DayInformation) CollectionsKt.firstOrNull(dayInformationList)) == null) ? null : dayInformation.getSku(), this.configureTicketsInteractor.getCanUseStartDate(), this.configureTicketsInteractor.getCanUseEndDate()));
        }
    }

    private final void setPartyMix(String facilityId) {
        List<PartyMixItem> listCreateNonVariablePricedPartyMix;
        Object next;
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        headerTitleAndDescriptionItem.setViewType(3);
        headerTitleAndDescriptionItem.setTitle(this.couchbaseResourceManager.getSelectPartyString("title"));
        headerTitleAndDescriptionItem.setDescription(this.couchbaseResourceManager.getSelectPartyString("description"));
        headerTitleAndDescriptionItem.setAnnounceAccessibility(false);
        if (!this.configureTicketsInteractor.getIsVariablePricing(this.numberOfDaysSelected) || hasSeasonalPassFeature()) {
            KConfigureTicketsInteractor kConfigureTicketsInteractor = this.configureTicketsInteractor;
            int i = this.numberOfDaysSelected;
            SellableProduct sellableProduct = this.sellableProduct;
            Intrinsics.checkNotNull(sellableProduct);
            listCreateNonVariablePricedPartyMix = kConfigureTicketsInteractor.createNonVariablePricedPartyMix(i, sellableProduct, this.couchbaseResourceManager);
            KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = this.analyticsManager;
            if (kConfigureTicketsAnalyticsManager != null) {
                int i2 = this.numberOfDaysSelected;
                CalendarDelegate calendarDelegate = this.calendarDelegate;
                Integer numValueOf = calendarDelegate != null ? Integer.valueOf(calendarDelegate.getCalendarWindow()) : null;
                CalendarDelegate calendarDelegate2 = this.calendarDelegate;
                String stringCurrentCalendar = calendarDelegate2 != null ? calendarDelegate2.getStringCurrentCalendar() : null;
                String strAnalyticsTicketTypeLabelForSellableProduct = analyticsTicketTypeLabelForSellableProduct(this.sellableProduct);
                ParkItem parkItem = this.parkSelected;
                kConfigureTicketsAnalyticsManager.trackSelectNumberOfTicketsRevealState(i2, numValueOf, stringCurrentCalendar, strAnalyticsTicketTypeLabelForSellableProduct, parkItem != null ? parkItem.getPark() : null);
            }
            CollectionsKt.sort(listCreateNonVariablePricedPartyMix);
        } else {
            CalendarParams.Builder builderNewBuilder = CalendarParams.newBuilder();
            builderNewBuilder.withPartyMixItems(new ArrayList()).withNumberOfDays(this.numberOfDaysSelected);
            if (facilityId != null) {
                builderNewBuilder.withFacilityId(facilityId);
            }
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView != null) {
                builderNewBuilder.withDayItem(kTicketConfigurationView.getSelectedDayItem()).withCalendarItem(kTicketConfigurationView.getCalendarItem()).withSellableProduct(this.sellableProduct);
            }
            CalendarDelegate calendarDelegate3 = this.calendarDelegate;
            Intrinsics.checkNotNull(calendarDelegate3);
            listCreateNonVariablePricedPartyMix = calendarDelegate3.getPartyMixItems(builderNewBuilder.build());
            Intrinsics.checkNotNullExpressionValue(listCreateNonVariablePricedPartyMix, "getPartyMixItems(...)");
            KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager2 = this.analyticsManager;
            if (kConfigureTicketsAnalyticsManager2 != null) {
                int i3 = this.numberOfDaysSelected;
                CalendarDelegate calendarDelegate4 = this.calendarDelegate;
                Integer numValueOf2 = calendarDelegate4 != null ? Integer.valueOf(calendarDelegate4.getCalendarWindow()) : null;
                CalendarDelegate calendarDelegate5 = this.calendarDelegate;
                String stringCurrentCalendar2 = calendarDelegate5 != null ? calendarDelegate5.getStringCurrentCalendar() : null;
                String strAnalyticsTicketTypeLabelForSellableProduct2 = analyticsTicketTypeLabelForSellableProduct(this.sellableProduct);
                ParkItem parkItem2 = this.parkSelected;
                kConfigureTicketsAnalyticsManager2.trackSelectNumberOfTicketsRevealState(i3, numValueOf2, stringCurrentCalendar2, strAnalyticsTicketTypeLabelForSellableProduct2, parkItem2 != null ? parkItem2.getPark() : null);
            }
            CollectionsKt.sort(listCreateNonVariablePricedPartyMix);
        }
        List<PartyMixItem> list = this.persistedPartyMixList;
        if (list == null || list.isEmpty()) {
            Intrinsics.checkNotNull(listCreateNonVariablePricedPartyMix, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem>");
            this.persistedPartyMixList = TypeIntrinsics.asMutableList(listCreateNonVariablePricedPartyMix);
        } else {
            for (PartyMixItem partyMixItem : listCreateNonVariablePricedPartyMix) {
                List<PartyMixItem> list2 = this.persistedPartyMixList;
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((PartyMixItem) next).getAgeGroup() != partyMixItem.getAgeGroup());
                    PartyMixItem partyMixItem2 = (PartyMixItem) next;
                    if (partyMixItem2 != null) {
                        partyMixItem.setValue(partyMixItem2.getValue());
                    }
                }
            }
        }
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null) {
            kTicketConfigurationView2.setPartyMix(headerTitleAndDescriptionItem, listCreateNonVariablePricedPartyMix);
        }
    }

    static /* synthetic */ void setPartyMix$default(KConfigureTicketsPresenter kConfigureTicketsPresenter, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        kConfigureTicketsPresenter.setPartyMix(str);
    }

    private final void setSelectedTicketNameAndValidDate() {
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        headerTitleAndDescriptionItem.setViewType(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        headerTitleAndDescriptionItem.setTitle(getSelectedTicketName());
        if (this.configureTicketsInteractor.getIsVariablePricing(this.numberOfDaysSelected) && !hasSeasonalPassFeature()) {
            headerTitleAndDescriptionItem.setDescription(getValidDateText());
        }
        headerTitleAndDescriptionItem.setAnnounceAccessibilityContent(getCurrentSelectionsAccessibilityText());
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.setSelectedTicketNameAndValidDate(headerTitleAndDescriptionItem);
        }
    }

    private final void setSelectedTicketPricePerCount() {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.setSelectedTicketPricePerCount(createPricePerCountItems());
        }
    }

    private final void setSelectedTicketTitle() {
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        headerTitleAndDescriptionItem.setViewType(RecyclerViewConstants.SELECTED_TICKET_TITLE);
        headerTitleAndDescriptionItem.setTitle(this.couchbaseResourceManager.getPriceSummaryString("title"));
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.setSelectedTicketTitle(headerTitleAndDescriptionItem);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[PHI: r1
  0x003a: PHI (r1v17 java.lang.String) = (r1v15 java.lang.String), (r1v20 java.lang.String) binds: [B:24:0x0046, B:17:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    private final void setupCalendar() {
        Date date;
        String calendarTitleMultiDay;
        String calendarDescriptionMultiDay;
        String calendarLinkText;
        String calendarLink;
        DayItem selectedDayItem;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String canUseStartDate = this.configureTicketsInteractor.getCanUseStartDate();
        Calendar nowTrimedCalendar = CalendarUtils.getNowTrimedCalendar(this.time);
        if (canUseStartDate != null) {
            try {
                date = simpleDateFormat.parse(canUseStartDate);
            } catch (ParseException e) {
                e.getMessage();
                date = null;
            }
        } else {
            date = null;
        }
        SellableProduct sellableProduct = this.sellableProduct;
        if (sellableProduct != null) {
            if (this.numberOfDaysSelected == 1) {
                calendarTitleMultiDay = sellableProduct != null ? sellableProduct.getCalendarTitleSingleDay() : null;
                SellableProduct sellableProduct2 = this.sellableProduct;
                if (sellableProduct2 != null) {
                    calendarDescriptionMultiDay = sellableProduct2.getCalendarDescriptionSingleDay();
                } else {
                    calendarDescriptionMultiDay = null;
                }
            } else {
                calendarTitleMultiDay = sellableProduct != null ? sellableProduct.getCalendarTitleMultiDay() : null;
                SellableProduct sellableProduct3 = this.sellableProduct;
                if (sellableProduct3 != null) {
                    calendarDescriptionMultiDay = sellableProduct3.getCalendarDescriptionMultiDay();
                } else {
                    calendarDescriptionMultiDay = null;
                }
            }
            SellableProduct sellableProduct4 = this.sellableProduct;
            calendarLinkText = sellableProduct4 != null ? sellableProduct4.getCalendarLinkText() : null;
            SellableProduct sellableProduct5 = this.sellableProduct;
            calendarLink = sellableProduct5 != null ? sellableProduct5.getCalendarLink() : null;
        } else {
            calendarTitleMultiDay = null;
            calendarDescriptionMultiDay = null;
            calendarLinkText = null;
            calendarLink = null;
        }
        CalendarParams.Builder builderWithNumberOfDays = CalendarParams.newBuilder().withNumberOfDays(this.numberOfDaysSelected);
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        CalendarParams.Builder builderWithFpAvailability = builderWithNumberOfDays.withLowestRate((kTicketConfigurationView == null || (selectedDayItem = kTicketConfigurationView.getSelectedDayItem()) == null) ? null : selectedDayItem.getFormattedPrice()).withCalendarSectionTitle(calendarTitleMultiDay).withCalendarSectionDescription(calendarDescriptionMultiDay).withCalendarSectionLinkText(calendarLinkText).withCalendarSectionLink(calendarLink).withSellableProduct(this.sellableProduct).withFpAvailability(false);
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        CalendarParams.Builder calendarItemVisible = builderWithFpAvailability.setCalendarItemVisible((kTicketConfigurationView2 != null ? kTicketConfigurationView2.getCalendarItem() : null) != null);
        if (date != null && date.after(nowTrimedCalendar.getTime())) {
            nowTrimedCalendar = Calendar.getInstance();
            nowTrimedCalendar.setTime(date);
        }
        CalendarParams calendarParamsBuild = calendarItemVisible.withCalendar(nowTrimedCalendar).build();
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        if (calendarDelegate != null) {
            calendarDelegate.setupCalendar(calendarParamsBuild, new CalendarDelegateImpl.SetupCalendarListener() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.KConfigureTicketsPresenter.setupCalendar.2
                @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl.SetupCalendarListener
                public void onChangeCalendarTitle(CalendarTitleAndDescriptionItem titleItem) {
                    Intrinsics.checkNotNullParameter(titleItem, "titleItem");
                    KConfigureTicketsPresenter.this.changeCalendarTitleView(titleItem);
                }

                @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl.SetupCalendarListener
                public void onContinueFlow() {
                    KConfigureTicketsPresenter.this.onCalendarDateSelected(null);
                }

                @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl.SetupCalendarListener
                public void onShowCalendar(CalendarTitleAndDescriptionItem titleItem, CalendarItem calendarItem) {
                    Intrinsics.checkNotNullParameter(titleItem, "titleItem");
                    Intrinsics.checkNotNullParameter(calendarItem, "calendarItem");
                    KConfigureTicketsPresenter.this.addCalendarView(titleItem, calendarItem);
                }
            });
        }
    }

    private final void showError(Throwable throwable) {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.showErrorBanner(throwable);
        }
    }

    private final void trackCheckoutAction() {
        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = this.analyticsManager;
        if (kConfigureTicketsAnalyticsManager != null) {
            int i = this.numberOfDaysSelected;
            CalendarDelegate calendarDelegate = this.calendarDelegate;
            Integer numValueOf = calendarDelegate != null ? Integer.valueOf(calendarDelegate.getCalendarWindow()) : null;
            CalendarDelegate calendarDelegate2 = this.calendarDelegate;
            String stringCurrentCalendar = calendarDelegate2 != null ? calendarDelegate2.getStringCurrentCalendar() : null;
            String strAnalyticsTicketTypeLabelForSellableProduct = analyticsTicketTypeLabelForSellableProduct(this.sellableProduct);
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
            kConfigureTicketsAnalyticsManager.trackCheckoutAction(i, numValueOf, stringCurrentCalendar, strAnalyticsTicketTypeLabelForSellableProduct, kTicketConfigurationView != null ? kTicketConfigurationView.getPartyMixItems() : null, getProductString$ticket_commerce_ui_release());
        }
    }

    private final void trackTicketSelectionLoadState(List<TicketTypeItem> ticketTypes, List<? extends ParkItem> parkItemList) {
        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = this.analyticsManager;
        if (kConfigureTicketsAnalyticsManager != null) {
            int i = this.numberOfDaysSelected;
            CalendarDelegate calendarDelegate = this.calendarDelegate;
            Integer numValueOf = calendarDelegate != null ? Integer.valueOf(calendarDelegate.getCalendarWindow()) : null;
            CalendarDelegate calendarDelegate2 = this.calendarDelegate;
            kConfigureTicketsAnalyticsManager.trackTicketSelectionLoadState(i, numValueOf, calendarDelegate2 != null ? calendarDelegate2.getStringCurrentCalendar() : null, getTicketListString(ticketTypes), parkItemList);
        }
    }

    private final void updateBasicScreen(String facilityId) {
        updatePartyMixValues(facilityId);
        updateSelectedTicketAndTotal();
    }

    static /* synthetic */ void updateBasicScreen$default(KConfigureTicketsPresenter kConfigureTicketsPresenter, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        kConfigureTicketsPresenter.updateBasicScreen(str);
    }

    private final boolean updateCalendarDrawer() {
        if (updateCalendarDrawerItem() == null) {
            return false;
        }
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView == null) {
            return true;
        }
        kTicketConfigurationView.updateCalendarDrawer();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0385  */
    /* JADX WARN: Code duplicated, block: B:103:0x038e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0393  */
    /* JADX WARN: Code duplicated, block: B:107:0x039b  */
    /* JADX WARN: Code duplicated, block: B:108:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:111:0x03be  */
    /* JADX WARN: Code duplicated, block: B:116:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:119:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:122:0x03db  */
    /* JADX WARN: Code duplicated, block: B:124:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:126:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:129:0x0403  */
    /* JADX WARN: Code duplicated, block: B:156:0x046e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x0470  */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:83:0x0352  */
    /* JADX WARN: Code duplicated, block: B:96:0x0377  */
    /* JADX WARN: Code duplicated, block: B:99:0x0380  */
    private final KCalendarDrawerItem updateCalendarDrawerItem() {
        Calendar currentCalendar;
        KTicketConfigurationView kTicketConfigurationView;
        CalendarItem calendarItem;
        PriceCellMap priceCellMap;
        BigDecimal pricePerDay;
        String strReplace$default;
        String strReplace$default2;
        BigDecimal bigDecimal;
        String str;
        CalendarDelegate calendarDelegate;
        KTicketConfigurationView kTicketConfigurationView2;
        KTicketConfigurationView kTicketConfigurationView3;
        KTicketConfigurationView kTicketConfigurationView4;
        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager;
        CalendarErrorDrawerItem calendarErrorDrawerItem;
        CouchbaseResourceManager couchbaseResourceManager;
        String selectDateString;
        CouchbaseResourceManager couchbaseResourceManager2;
        String selectDateString2;
        KTicketConfigurationView kTicketConfigurationView5;
        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager2;
        Integer num;
        Calendar currentCalendar2;
        KTicketConfigurationView kTicketConfigurationView6;
        CalendarItem calendarItem2;
        PriceCellMap priceCellMap2;
        String str2;
        String strReplace$default3;
        String str3;
        CalendarDate calendarDate;
        String str4;
        boolean z;
        String str5;
        CalendarItem calendarItem3;
        PriceCellMap priceCellMap3;
        KTicketConfigurationView kTicketConfigurationView7 = (KTicketConfigurationView) this.view;
        KCalendarDrawerItem calendarDrawerItem = kTicketConfigurationView7 != null ? kTicketConfigurationView7.getCalendarDrawerItem() : null;
        KTicketConfigurationView kTicketConfigurationView8 = (KTicketConfigurationView) this.view;
        CalendarErrorDrawerItem calendarErrorDrawerItem2 = kTicketConfigurationView8 != null ? kTicketConfigurationView8.getCalendarErrorDrawerItem() : null;
        String selectDateString3 = this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TRAY_MULTI_DAY_DETAILS);
        BV bv = this.view;
        Intrinsics.checkNotNull(bv);
        DayItem selectedDayItem = ((KTicketConfigurationView) bv).getSelectedDayItem();
        Intrinsics.checkNotNull(selectedDayItem);
        BigDecimal bigDecimal2 = new BigDecimal(selectedDayItem.getNumberOfDays());
        String dateSelectedText = calendarDrawerItem != null ? calendarDrawerItem.getDateSelectedText() : null;
        if (isPricePerDayFromPriceCellMapEmpty()) {
            if (!this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForTicketsBlockoutDates"), false)) {
                return null;
            }
            CalendarDelegate calendarDelegate2 = this.calendarDelegate;
            if (calendarDelegate2 != null && (currentCalendar = calendarDelegate2.getCurrentCalendar()) != null && (kTicketConfigurationView = (KTicketConfigurationView) this.view) != null && (calendarItem = kTicketConfigurationView.getCalendarItem()) != null && (priceCellMap = calendarItem.getPriceCellMap()) != null) {
                priceCellMap.setUnavailableForPurchase(currentCalendar);
            }
            KTicketConfigurationView kTicketConfigurationView9 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView9 != null) {
                kTicketConfigurationView9.removeViewsBelowCalendar();
            }
            KTicketConfigurationView kTicketConfigurationView10 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView10 != null) {
                kTicketConfigurationView10.removeCalendarDrawer();
            }
            if (Intrinsics.areEqual(this.oldDateSelected, this.calendarDelegate.getCurrentCalendar())) {
                Integer num2 = this.oldNumberOfDaysSelected;
                int i = this.numberOfDaysSelected;
                if (num2 == null || num2.intValue() != i) {
                    if (calendarErrorDrawerItem2 != null) {
                        calendarErrorDrawerItem2.setRequestAccessibilityFocus(true);
                    }
                }
            } else if (calendarErrorDrawerItem2 != null) {
                calendarErrorDrawerItem2.setRequestAccessibilityFocus(true);
            }
            if (calendarErrorDrawerItem2 != null) {
                calendarErrorDrawerItem2.setNumDays(bigDecimal2.intValue());
                calendarErrorDrawerItem2.setUnavailableDates(this.unavailableDates);
                KTicketConfigurationView kTicketConfigurationView11 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView11 == null) {
                    return null;
                }
                kTicketConfigurationView11.updateCalendarErrorDrawer();
                return null;
            }
            CalendarErrorDrawerItem calendarErrorDrawerItem3 = new CalendarErrorDrawerItem();
            CouchbaseResourceManager couchbaseResourceManager3 = this.couchbaseResourceManager;
            calendarErrorDrawerItem3.setTitle(couchbaseResourceManager3 != null ? couchbaseResourceManager3.getSelectDateString(CouchbaseResourceConstants.INVALID_TITLE) : null);
            CouchbaseResourceManager couchbaseResourceManager4 = this.couchbaseResourceManager;
            calendarErrorDrawerItem3.setDescription(couchbaseResourceManager4 != null ? couchbaseResourceManager4.getSelectDateString(CouchbaseResourceConstants.INVALID_DETAILS) : null);
            calendarErrorDrawerItem3.setNumDays(bigDecimal2.intValue());
            calendarErrorDrawerItem3.setUnavailableDates(this.unavailableDates);
            KTicketConfigurationView kTicketConfigurationView12 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView12 == null) {
                return null;
            }
            kTicketConfigurationView12.addCalendarErrorDrawer(calendarErrorDrawerItem3);
            return null;
        }
        KTicketConfigurationView kTicketConfigurationView13 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView13 == null || (calendarItem3 = kTicketConfigurationView13.getCalendarItem()) == null || (priceCellMap3 = calendarItem3.getPriceCellMap()) == null) {
            pricePerDay = null;
        } else {
            CalendarDelegate calendarDelegate3 = this.calendarDelegate;
            Intrinsics.checkNotNull(calendarDelegate3);
            PriceCell priceCell = priceCellMap3.get(calendarDelegate3.getCurrentCalendar());
            if (priceCell != null) {
                pricePerDay = priceCell.getPricePerDay();
            } else {
                pricePerDay = null;
            }
        }
        if (selectedDayItem.getNumberOfDays() > 1) {
            String strReplace$default4 = StringsKt.replace$default(this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TRAY_PRICE_PER_DAY), "[numDays]", String.valueOf(selectedDayItem.getNumberOfDays()), false, 4, (Object) null);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str6 = String.format(TicketCommerceConstants.TWO_DECIMALS, Arrays.copyOf(new Object[]{pricePerDay}, 1));
            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
            String priceAddComma = PriceUtils.formatPriceAddComma(str6);
            Intrinsics.checkNotNullExpressionValue(priceAddComma, "formatPriceAddComma(...)");
            strReplace$default = StringsKt.replace$default(strReplace$default4, TicketCommerceConstants.SUBTOTAL_VARIABLE, priceAddComma, false, 4, (Object) null);
        } else {
            String selectDateString4 = this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TRAY_PRICE_PER_ONE_DAY);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str7 = String.format(TicketCommerceConstants.TWO_DECIMALS, Arrays.copyOf(new Object[]{pricePerDay}, 1));
            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
            strReplace$default = StringsKt.replace$default(selectDateString4, TicketCommerceConstants.SUBTOTAL_VARIABLE, str7, false, 4, (Object) null);
        }
        CalendarDelegate calendarDelegate4 = this.calendarDelegate;
        Intrinsics.checkNotNull(calendarDelegate4);
        CalendarDate startCalendarDate = calendarDelegate4.getStartCalendarDate(selectedDayItem.getNumberOfDays());
        CalendarDelegate calendarDelegate5 = this.calendarDelegate;
        Intrinsics.checkNotNull(calendarDelegate5);
        KTicketConfigurationView kTicketConfigurationView14 = (KTicketConfigurationView) this.view;
        ProductPricing currentCalendarProductPricing = calendarDelegate5.getCurrentCalendarProductPricing(kTicketConfigurationView14 != null ? kTicketConfigurationView14.getCalendarItem() : null, AgeGroup.ADULT);
        if (currentCalendarProductPricing == null) {
            CalendarDelegate calendarDelegate6 = this.calendarDelegate;
            Intrinsics.checkNotNull(calendarDelegate6);
            BV bv2 = this.view;
            Intrinsics.checkNotNull(bv2);
            CalendarItem calendarItem4 = ((KTicketConfigurationView) bv2).getCalendarItem();
            AgeGroup ageGroup = AgeGroup.CHILD;
            currentCalendarProductPricing = calendarDelegate6.getCurrentCalendarProductPricing(calendarItem4, ageGroup);
            this.defaultAgeGroup = ageGroup;
        }
        String strReplace$default5 = "";
        if (currentCalendarProductPricing != null) {
            BigDecimal lowestPrice = startCalendarDate.getLowestPrice();
            String selectDateString5 = this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TRAY_PRICE_PER_TICKET);
            String priceAddComma2 = PriceUtils.formatPriceAddComma(lowestPrice.toString());
            Intrinsics.checkNotNullExpressionValue(priceAddComma2, "formatPriceAddComma(...)");
            strReplace$default2 = StringsKt.replace$default(selectDateString5, TicketCommerceConstants.SUBTOTAL_VARIABLE, priceAddComma2, false, 4, (Object) null);
            bigDecimal = lowestPrice;
        } else {
            strReplace$default2 = "";
            bigDecimal = null;
        }
        if (startCalendarDate != null) {
            str = dateSelectedText;
            if (!Intrinsics.areEqual(startCalendarDate.getLowestPricePerDay(), startCalendarDate.getHighestPricePerDay())) {
                strReplace$default = this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TRAY_FROM) + strReplace$default;
                strReplace$default2 = this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TRAY_FROM) + strReplace$default2;
            }
            TicketCommerceResourceProvider ticketCommerceResourceProvider = this.ticketCommerceResourceProvider;
            CalendarDelegate calendarDelegate7 = this.calendarDelegate;
            Intrinsics.checkNotNull(calendarDelegate7);
            String strProvideSelectedDateText = ticketCommerceResourceProvider.provideSelectedDateText(calendarDelegate7.dateCurrentCalendarFormat());
            Intrinsics.checkNotNullExpressionValue(strProvideSelectedDateText, "provideSelectedDateText(...)");
            CalendarDelegate calendarDelegate8 = this.calendarDelegate;
            Intrinsics.checkNotNull(calendarDelegate8);
            String strDateCurrentCalendarFormat = calendarDelegate8.dateCurrentCalendarFormat();
            Intrinsics.checkNotNullExpressionValue(strDateCurrentCalendarFormat, "dateCurrentCalendarFormat(...)");
            if (startCalendarDate != null || !isDateAvailableForPurchase(startCalendarDate)) {
                if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForTicketsBlockoutDates"), false)) {
                    return null;
                }
                calendarDelegate = this.calendarDelegate;
                if (calendarDelegate != null && (currentCalendar2 = calendarDelegate.getCurrentCalendar()) != null && (kTicketConfigurationView6 = (KTicketConfigurationView) this.view) != null && (calendarItem2 = kTicketConfigurationView6.getCalendarItem()) != null && (priceCellMap2 = calendarItem2.getPriceCellMap()) != null) {
                    priceCellMap2.setUnavailableForPurchase(currentCalendar2);
                }
                kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView2 != null) {
                    kTicketConfigurationView2.removeViewsBelowCalendar();
                }
                kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView3 != null) {
                    kTicketConfigurationView3.removeCalendarDrawer();
                }
                if (calendarErrorDrawerItem2 == null) {
                    calendarErrorDrawerItem2.setNumDays(bigDecimal2.intValue());
                    calendarErrorDrawerItem2.setUnavailableDates(this.unavailableDates);
                    kTicketConfigurationView4 = (KTicketConfigurationView) this.view;
                    if (kTicketConfigurationView4 != null) {
                        kTicketConfigurationView4.updateCalendarErrorDrawer();
                    }
                    kConfigureTicketsAnalyticsManager = this.analyticsManager;
                    if (kConfigureTicketsAnalyticsManager != null) {
                        return null;
                    }
                    kConfigureTicketsAnalyticsManager.trackTicketAlertAction(calendarErrorDrawerItem2.getTitle(), calendarErrorDrawerItem2.getDescription());
                    return null;
                }
                calendarErrorDrawerItem = new CalendarErrorDrawerItem();
                couchbaseResourceManager = this.couchbaseResourceManager;
                if (couchbaseResourceManager != null) {
                    selectDateString = couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.INVALID_TITLE);
                } else {
                    selectDateString = null;
                }
                calendarErrorDrawerItem.setTitle(selectDateString);
                couchbaseResourceManager2 = this.couchbaseResourceManager;
                if (couchbaseResourceManager2 != null) {
                    selectDateString2 = couchbaseResourceManager2.getSelectDateString(CouchbaseResourceConstants.INVALID_DETAILS);
                } else {
                    selectDateString2 = null;
                }
                calendarErrorDrawerItem.setDescription(selectDateString2);
                calendarErrorDrawerItem.setNumDays(bigDecimal2.intValue());
                calendarErrorDrawerItem.setUnavailableDates(this.unavailableDates);
                if (Intrinsics.areEqual(this.oldDateSelected, this.calendarDelegate.getCurrentCalendar())) {
                    num = this.oldNumberOfDaysSelected;
                    int i2 = this.numberOfDaysSelected;
                    if (num != null || num.intValue() != i2) {
                        calendarErrorDrawerItem.setRequestAccessibilityFocus(true);
                    }
                } else {
                    calendarErrorDrawerItem.setRequestAccessibilityFocus(true);
                }
                kTicketConfigurationView5 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView5 != null) {
                    kTicketConfigurationView5.addCalendarErrorDrawer(calendarErrorDrawerItem);
                }
                kConfigureTicketsAnalyticsManager2 = this.analyticsManager;
                if (kConfigureTicketsAnalyticsManager2 != null) {
                    return null;
                }
                kConfigureTicketsAnalyticsManager2.trackTicketAlertAction(calendarErrorDrawerItem.getTitle(), calendarErrorDrawerItem.getDescription());
                return null;
            }
            CalendarDelegate calendarDelegate9 = this.calendarDelegate;
            Intrinsics.checkNotNull(calendarDelegate9);
            String strDateMonthFormat = calendarDelegate9.dateMonthFormat(startCalendarDate.getEndDate());
            Intrinsics.checkNotNullExpressionValue(strDateMonthFormat, "dateMonthFormat(...)");
            if (strDateCurrentCalendarFormat.compareTo(strDateMonthFormat) == 0) {
                strReplace$default3 = StringsKt.replace$default(this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TRAY_VALID_DATES_ONE_DAY), TicketCommerceConstants.DATE_VARIABLE, strDateCurrentCalendarFormat, false, 4, (Object) null);
                str3 = strDateMonthFormat;
                str2 = strDateCurrentCalendarFormat;
            } else {
                str2 = strDateCurrentCalendarFormat;
                strReplace$default3 = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TRAY_VALID_DATES), "[numDays]", String.valueOf(selectedDayItem.getNumberOfDays()), false, 4, (Object) null), "[from]", strDateCurrentCalendarFormat, false, 4, (Object) null), "[to]", strDateMonthFormat, false, 4, (Object) null);
                str3 = strDateMonthFormat;
            }
            String str8 = strReplace$default3;
            if (!Intrinsics.areEqual(startCalendarDate.getLowestPrice(), startCalendarDate.getHighestPrice())) {
                String strReplace$default6 = StringsKt.replace$default(this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TRAY_PRICE_RANGE), "[numDays]", String.valueOf(selectedDayItem.getNumberOfDays()), false, 4, (Object) null);
                String priceAddComma3 = PriceUtils.formatPriceAddComma(startCalendarDate.getLowestPrice().toString());
                Intrinsics.checkNotNullExpressionValue(priceAddComma3, "formatPriceAddComma(...)");
                String strReplace$default7 = StringsKt.replace$default(strReplace$default6, TicketCommerceConstants.LOWEST_PRICE_VARIABLE, priceAddComma3, false, 4, (Object) null);
                String priceAddComma4 = PriceUtils.formatPriceAddComma(startCalendarDate.getHighestPrice().toString());
                Intrinsics.checkNotNullExpressionValue(priceAddComma4, "formatPriceAddComma(...)");
                strReplace$default5 = StringsKt.replace$default(strReplace$default7, TicketCommerceConstants.HIGHEST_PRICE_VARIABLE, priceAddComma4, false, 4, (Object) null);
            }
            String selectDateString6 = this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TRAY_LINK_TEXT);
            String selectDateString7 = this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TRAY_LINK);
            CouchbaseResourceManager couchbaseResourceManager5 = this.couchbaseResourceManager;
            String selectDateString8 = couchbaseResourceManager5 != null ? couchbaseResourceManager5.getSelectDateString(CouchbaseResourceConstants.TRAY_DISCLAIMER) : null;
            if (calendarDrawerItem == null) {
                str4 = str;
                String str9 = strReplace$default2;
                String str10 = strReplace$default5;
                z = true;
                str5 = strProvideSelectedDateText;
                calendarDate = startCalendarDate;
                calendarDrawerItem = new KCalendarDrawerItem(selectDateString3, strReplace$default, str9, str8, pricePerDay, bigDecimal, bigDecimal2.intValue(), str5, str2, str3, this.defaultAgeGroup, selectDateString8, str10, selectDateString6, selectDateString7);
            } else {
                String str11 = strReplace$default2;
                calendarDate = startCalendarDate;
                String str12 = strReplace$default5;
                str4 = str;
                z = true;
                str5 = strProvideSelectedDateText;
                calendarDrawerItem.setPricePerDay(strReplace$default);
                calendarDrawerItem.setPricePerTicket(str11);
                calendarDrawerItem.setTicketDates(str8);
                calendarDrawerItem.setNumberOfDays(bigDecimal2.intValue());
                calendarDrawerItem.setBdPricePerDay(pricePerDay);
                calendarDrawerItem.setBdPricePerTicket(bigDecimal);
                calendarDrawerItem.setDateSelectedText(str5);
                calendarDrawerItem.setStartDate(str2);
                calendarDrawerItem.setEndDate(str3);
                calendarDrawerItem.setValidityDatesDisclaimer(selectDateString8);
                calendarDrawerItem.setTrayPriceRange(str12);
            }
            if (!Intrinsics.areEqual(str4, str5)) {
                calendarDrawerItem.setRequestAccessibilityFocus(z);
            }
            BigDecimal lowestPricePerDay = calendarDate.getLowestPricePerDay();
            if (lowestPricePerDay == null || lowestPricePerDay.equals(calendarDate.getHighestPricePerDay())) {
                calendarDrawerItem.setTrayOneDayFromPricing(null);
            } else {
                calendarDrawerItem.setTrayOneDayFromPricing(getTrayDayFromPricing(calendarDate));
            }
            KTicketConfigurationView kTicketConfigurationView15 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView15 != null) {
                kTicketConfigurationView15.removeCalendarErrorDrawer();
            }
            return calendarDrawerItem;
        }
        str = dateSelectedText;
        TicketCommerceResourceProvider ticketCommerceResourceProvider2 = this.ticketCommerceResourceProvider;
        CalendarDelegate calendarDelegate10 = this.calendarDelegate;
        Intrinsics.checkNotNull(calendarDelegate10);
        String strProvideSelectedDateText2 = ticketCommerceResourceProvider2.provideSelectedDateText(calendarDelegate10.dateCurrentCalendarFormat());
        Intrinsics.checkNotNullExpressionValue(strProvideSelectedDateText2, "provideSelectedDateText(...)");
        CalendarDelegate calendarDelegate11 = this.calendarDelegate;
        Intrinsics.checkNotNull(calendarDelegate11);
        String strDateCurrentCalendarFormat2 = calendarDelegate11.dateCurrentCalendarFormat();
        Intrinsics.checkNotNullExpressionValue(strDateCurrentCalendarFormat2, "dateCurrentCalendarFormat(...)");
        if (startCalendarDate != null) {
        }
        if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForTicketsBlockoutDates"), false)) {
            return null;
        }
        calendarDelegate = this.calendarDelegate;
        if (calendarDelegate != null) {
            priceCellMap2.setUnavailableForPurchase(currentCalendar2);
        }
        kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null) {
            kTicketConfigurationView2.removeViewsBelowCalendar();
        }
        kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView3 != null) {
            kTicketConfigurationView3.removeCalendarDrawer();
        }
        if (calendarErrorDrawerItem2 == null) {
            calendarErrorDrawerItem2.setNumDays(bigDecimal2.intValue());
            calendarErrorDrawerItem2.setUnavailableDates(this.unavailableDates);
            kTicketConfigurationView4 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView4 != null) {
                kTicketConfigurationView4.updateCalendarErrorDrawer();
            }
            kConfigureTicketsAnalyticsManager = this.analyticsManager;
            if (kConfigureTicketsAnalyticsManager != null) {
                return null;
            }
            kConfigureTicketsAnalyticsManager.trackTicketAlertAction(calendarErrorDrawerItem2.getTitle(), calendarErrorDrawerItem2.getDescription());
            return null;
        }
        calendarErrorDrawerItem = new CalendarErrorDrawerItem();
        couchbaseResourceManager = this.couchbaseResourceManager;
        if (couchbaseResourceManager != null) {
            selectDateString = couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.INVALID_TITLE);
        } else {
            selectDateString = null;
        }
        calendarErrorDrawerItem.setTitle(selectDateString);
        couchbaseResourceManager2 = this.couchbaseResourceManager;
        if (couchbaseResourceManager2 != null) {
            selectDateString2 = couchbaseResourceManager2.getSelectDateString(CouchbaseResourceConstants.INVALID_DETAILS);
        } else {
            selectDateString2 = null;
        }
        calendarErrorDrawerItem.setDescription(selectDateString2);
        calendarErrorDrawerItem.setNumDays(bigDecimal2.intValue());
        calendarErrorDrawerItem.setUnavailableDates(this.unavailableDates);
        if (Intrinsics.areEqual(this.oldDateSelected, this.calendarDelegate.getCurrentCalendar())) {
            num = this.oldNumberOfDaysSelected;
            int i3 = this.numberOfDaysSelected;
            if (num != null) {
                calendarErrorDrawerItem.setRequestAccessibilityFocus(true);
            } else {
                calendarErrorDrawerItem.setRequestAccessibilityFocus(true);
            }
        } else {
            calendarErrorDrawerItem.setRequestAccessibilityFocus(true);
        }
        kTicketConfigurationView5 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView5 != null) {
            kTicketConfigurationView5.addCalendarErrorDrawer(calendarErrorDrawerItem);
        }
        kConfigureTicketsAnalyticsManager2 = this.analyticsManager;
        if (kConfigureTicketsAnalyticsManager2 != null) {
            return null;
        }
        kConfigureTicketsAnalyticsManager2.trackTicketAlertAction(calendarErrorDrawerItem.getTitle(), calendarErrorDrawerItem.getDescription());
        return null;
    }

    private final void updateCalendarPriceCellMap() {
        CalendarItem calendarItem;
        CalendarDate calendarDate;
        CalendarItem calendarItem2;
        PriceCellMap priceCellMap = new PriceCellMap(this.time);
        if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForTicketsBlockoutDates"), false)) {
            CalendarDelegate calendarDelegate = this.calendarDelegate;
            Intrinsics.checkNotNull(calendarDelegate);
            BV bv = this.view;
            Intrinsics.checkNotNull(bv);
            DayItem selectedDayItem = ((KTicketConfigurationView) bv).getSelectedDayItem();
            Intrinsics.checkNotNull(selectedDayItem);
            TreeMap<Date, CalendarDate> calendarDatesMapForNumberOfDays = calendarDelegate.getCalendarDatesMapForNumberOfDays(selectedDayItem.getNumberOfDays());
            ArrayList arrayListI = q1.i();
            Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            if (this.dateNow.before(this.maxCalendarDate) || CalendarUtils.isSameDate(this.dateNow, this.maxCalendarDate)) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(this.dateNow.getTime());
                while (true) {
                    if (!calendar.before(this.maxCalendarDate) && !Intrinsics.areEqual(calendar, this.maxCalendarDate)) {
                        break;
                    }
                    Date time = calendar.getTime();
                    try {
                        time = simpleDateFormat.parse(simpleDateFormat.format(time));
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                    if (calendarDatesMapForNumberOfDays != null && calendarDatesMapForNumberOfDays.get(time) != null) {
                        CalendarDate calendarDate2 = calendarDatesMapForNumberOfDays.get(time);
                        Intrinsics.checkNotNull(calendarDate2);
                        Date currentDate = calendarDate2.getCurrentDate();
                        try {
                            currentDate = simpleDateFormat.parse(simpleDateFormat.format(currentDate));
                        } catch (ParseException e2) {
                            e2.printStackTrace();
                        }
                        Date date = currentDate;
                        HashMap mapT = t1.t();
                        Intrinsics.checkNotNullExpressionValue(mapT, "newHashMap(...)");
                        CalendarDate calendarDate3 = calendarDatesMapForNumberOfDays.get(date);
                        BigDecimal lowestPricePerDay = null;
                        if ((calendarDate3 != null ? calendarDate3.getLowestPricePerDay() : null) != null && (calendarDate = calendarDatesMapForNumberOfDays.get(date)) != null) {
                            lowestPricePerDay = calendarDate.getLowestPricePerDay();
                        }
                        BigDecimal bigDecimal = lowestPricePerDay;
                        CalendarDate calendarDate4 = calendarDatesMapForNumberOfDays.get(date);
                        Intrinsics.checkNotNull(calendarDate4);
                        String formattedPricePerDay = calendarDate4.isAvailable() ? getFormattedPricePerDay(calendarDate4) : "Unavailable";
                        CalendarDate calendarDate5 = calendarDatesMapForNumberOfDays.get(date);
                        Intrinsics.checkNotNull(calendarDate5);
                        for (Map.Entry<AgeGroup, CalendarPricing> entry : calendarDate5.getPricePerAgeGroup().entrySet()) {
                            if (entry != null && date != null && (date.before(this.maxCalendarDate.getTime()) || CalendarUtils.isSameDay(date, this.maxCalendarDate.getTime()))) {
                                mapT.put(entry.getKey(), entry.getValue().getProductPricing());
                            }
                        }
                        arrayListI.add(new n80.e(calendar, calendar));
                        if (formattedPricePerDay != null) {
                            priceCellMap.put(date, new PriceCell(date, mapT, bigDecimal, formattedPricePerDay, false));
                        }
                    }
                    calendar.add(5, 1);
                }
            }
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView != null && (calendarItem2 = kTicketConfigurationView.getCalendarItem()) != null) {
                calendarItem2.setSelectableList(arrayListI);
            }
        } else {
            CalendarDelegate calendarDelegate2 = this.calendarDelegate;
            Intrinsics.checkNotNull(calendarDelegate2);
            BV bv2 = this.view;
            Intrinsics.checkNotNull(bv2);
            DayItem selectedDayItem2 = ((KTicketConfigurationView) bv2).getSelectedDayItem();
            Intrinsics.checkNotNull(selectedDayItem2);
            List<CalendarDate> calendarDatesForNumberOfDays = calendarDelegate2.getCalendarDatesForNumberOfDays(selectedDayItem2.getNumberOfDays());
            if (calendarDatesForNumberOfDays != null && (this.dateNow.before(this.maxCalendarDate) || CalendarUtils.isSameDate(this.dateNow, this.maxCalendarDate))) {
                for (CalendarDate calendarDate6 : calendarDatesForNumberOfDays) {
                    HashMap mapT2 = t1.t();
                    Intrinsics.checkNotNullExpressionValue(mapT2, "newHashMap(...)");
                    BigDecimal lowestPricePerDay2 = calendarDate6.getLowestPricePerDay();
                    String formattedPricePerDay2 = getFormattedPricePerDay(calendarDate6);
                    SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd");
                    Date currentDate2 = calendarDate6.getCurrentDate();
                    try {
                        currentDate2 = simpleDateFormat2.parse(simpleDateFormat2.format(currentDate2));
                    } catch (ParseException e3) {
                        e3.printStackTrace();
                    }
                    Date date2 = currentDate2;
                    for (Map.Entry<AgeGroup, CalendarPricing> entry2 : calendarDate6.getPricePerAgeGroup().entrySet()) {
                        if (entry2 != null && date2 != null && (date2.before(this.maxCalendarDate.getTime()) || CalendarUtils.isSameDay(date2, this.maxCalendarDate.getTime()))) {
                            mapT2.put(entry2.getKey(), entry2.getValue().getProductPricing());
                        }
                    }
                    if (formattedPricePerDay2 != null && lowestPricePerDay2 != null) {
                        Intrinsics.checkNotNull(date2);
                        priceCellMap.put(date2, new PriceCell(date2, mapT2, lowestPricePerDay2, formattedPricePerDay2, false));
                    }
                }
            }
        }
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 == null || (calendarItem = kTicketConfigurationView2.getCalendarItem()) == null) {
            return;
        }
        calendarItem.setPriceCellMap(priceCellMap);
    }

    private final void updateContinueButton(int partyMixSum) {
        KTicketConfigurationView kTicketConfigurationView;
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if ((kTicketConfigurationView2 != null ? kTicketConfigurationView2.getContinueButtonItem() : null) == null) {
            if (partyMixSum > 0) {
                addContinueButton();
            }
        } else {
            if (partyMixSum != 0 || (kTicketConfigurationView = (KTicketConfigurationView) this.view) == null) {
                return;
            }
            kTicketConfigurationView.removeContinueButtonItem();
        }
    }

    private final void updateCurrentSelectedTicketTitlesSection(int partyMixSum) {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if ((kTicketConfigurationView != null ? kTicketConfigurationView.getCurrentSelectedTitle() : null) != null) {
            if (partyMixSum == 0) {
                removeCurrentSelectionsSection();
            }
        } else if (partyMixSum > 0) {
            setSelectedTicketTitle();
            setSelectedTicketNameAndValidDate();
        }
    }

    private final void updateCurrentSelectionSubtotal() {
        if (calculatePartyItemsSum() <= 0) {
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView != null) {
                kTicketConfigurationView.removeCurrentSelectionSubtotal();
            }
            KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView2 != null) {
                kTicketConfigurationView2.removeLastDividingLine();
                return;
            }
            return;
        }
        KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
        CurrentSelectionSubtotalItem currentSelectionSubtotalItem = kTicketConfigurationView3 != null ? kTicketConfigurationView3.getCurrentSelectionSubtotalItem() : null;
        if (currentSelectionSubtotalItem != null) {
            currentSelectionSubtotalItem.setTax(calculateTax());
        }
        if (currentSelectionSubtotalItem != null) {
            currentSelectionSubtotalItem.setSubtotal(calculateCurrentSelectionSubtotal());
        }
        if (currentSelectionSubtotalItem != null) {
            currentSelectionSubtotalItem.setContentDescription(getCurrentSelectionsAccessibilityText());
        }
        KTicketConfigurationView kTicketConfigurationView4 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView4 != null) {
            kTicketConfigurationView4.updateCurrentSelectionSubtotal();
        }
    }

    private final void updatePartyMix(boolean isEnable) {
        BV bv = this.view;
        Intrinsics.checkNotNull(bv);
        List<PartyMixItem> partyMixItems = ((KTicketConfigurationView) bv).getPartyMixItems();
        for (PartyMixItem partyMixItem : partyMixItems == null ? CollectionsKt.emptyList() : partyMixItems) {
            partyMixItem.setEnabled(partyMixItem.getValue() < 20 && isEnable);
        }
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.updatePartyMix(partyMixItems);
        }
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
    private final void updatePartyMixValues(String facilityId) {
        KTicketConfigurationView kTicketConfigurationView;
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        List<PartyMixItem> listUpdateNonVariablePricedPartyMix = null;
        List<PartyMixItem> partyMixItems = kTicketConfigurationView2 != null ? kTicketConfigurationView2.getPartyMixItems() : null;
        if (!this.configureTicketsInteractor.getIsVariablePricing(this.numberOfDaysSelected) || hasSeasonalPassFeature()) {
            if (partyMixItems != null) {
                KConfigureTicketsInteractor kConfigureTicketsInteractor = this.configureTicketsInteractor;
                int i = this.numberOfDaysSelected;
                SellableProduct sellableProduct = this.sellableProduct;
                Intrinsics.checkNotNull(sellableProduct);
                listUpdateNonVariablePricedPartyMix = kConfigureTicketsInteractor.updateNonVariablePricedPartyMix(partyMixItems, i, sellableProduct, this.couchbaseResourceManager);
            }
            partyMixItems = listUpdateNonVariablePricedPartyMix;
        } else {
            KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
            DayItem selectedDayItem = kTicketConfigurationView3 != null ? kTicketConfigurationView3.getSelectedDayItem() : null;
            if (partyMixItems != null && selectedDayItem != null) {
                CalendarParams.Builder builderWithFpAvailability = CalendarParams.newBuilder().withNumberOfDays(selectedDayItem.getNumberOfDays()).withPartyMixItems(partyMixItems).withFpAvailability(false);
                if (facilityId != null) {
                    builderWithFpAvailability.withFacilityId(facilityId);
                }
                BV bv = this.view;
                Intrinsics.checkNotNull(bv);
                builderWithFpAvailability.withCalendarItem(((KTicketConfigurationView) bv).getCalendarItem()).withSellableProduct(this.sellableProduct);
                CalendarDelegate calendarDelegate = this.calendarDelegate;
                Intrinsics.checkNotNull(calendarDelegate);
                partyMixItems = calendarDelegate.updatePartyMixItems(builderWithFpAvailability.build());
            }
        }
        if (partyMixItems == null || (kTicketConfigurationView = (KTicketConfigurationView) this.view) == null) {
            return;
        }
        kTicketConfigurationView.updatePartyMix(partyMixItems);
    }

    static /* synthetic */ void updatePartyMixValues$default(KConfigureTicketsPresenter kConfigureTicketsPresenter, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        kConfigureTicketsPresenter.updatePartyMixValues(str);
    }

    private final void updateSelectedTicketAndTotal() {
        updateSelectedTicketNameAndValidDate();
        updateSelectedTicketPricePerCount();
        updateTax(calculatePartyItemsSum());
        updateSubtotal(calculatePartyItemsSum());
    }

    private final void updateSelectedTicketNameAndValidDate() {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        HeaderTitleAndDescriptionItem selectedTicketNameAndValidDate = kTicketConfigurationView != null ? kTicketConfigurationView.getSelectedTicketNameAndValidDate() : null;
        if (selectedTicketNameAndValidDate != null) {
            selectedTicketNameAndValidDate.setTitle(getSelectedTicketName());
            if (this.configureTicketsInteractor.getIsVariablePricing(this.numberOfDaysSelected) && !hasSeasonalPassFeature()) {
                selectedTicketNameAndValidDate.setDescription(getValidDateText());
            }
            selectedTicketNameAndValidDate.setAnnounceAccessibilityContent(getCurrentSelectionsAccessibilityText());
            KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView2 != null) {
                kTicketConfigurationView2.updateSelectedTicketNameAndValidDate();
            }
        }
    }

    private final void updateSelectedTicketNameAndValidDateAccessibility() {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        HeaderTitleAndDescriptionItem selectedTicketNameAndValidDate = kTicketConfigurationView != null ? kTicketConfigurationView.getSelectedTicketNameAndValidDate() : null;
        if (selectedTicketNameAndValidDate != null) {
            selectedTicketNameAndValidDate.setAnnounceAccessibilityContent(getCurrentSelectionsAccessibilityText());
            KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView2 != null) {
                kTicketConfigurationView2.updateSelectedTicketNameAndValidDate();
            }
        }
    }

    private final void updateSelectedTicketPricePerCount() {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        List<PricePerCountItem> pricePerCountItems = kTicketConfigurationView != null ? kTicketConfigurationView.getPricePerCountItems() : null;
        int iCalculatePartyItemsSum = calculatePartyItemsSum();
        updateCurrentSelectedTicketTitlesSection(iCalculatePartyItemsSum);
        if (iCalculatePartyItemsSum > 0) {
            BV bv = this.view;
            Intrinsics.checkNotNull(bv);
            if (!((KTicketConfigurationView) bv).isSelectedTicketPricePerCountAdded()) {
                setSelectedTicketPricePerCount();
            }
            for (PricePerCountItem pricePerCountItem : pricePerCountItems == null ? CollectionsKt.emptyList() : pricePerCountItems) {
                KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
                List<PartyMixItem> partyMixItems = kTicketConfigurationView2 != null ? kTicketConfigurationView2.getPartyMixItems() : null;
                if (partyMixItems == null) {
                    partyMixItems = CollectionsKt.emptyList();
                }
                for (PartyMixItem partyMixItem : partyMixItems) {
                    if (pricePerCountItem.getAgeGroup() == partyMixItem.getAgeGroup()) {
                        BigDecimal subtotal = partyMixItem.getProductPricing().getSubtotal();
                        pricePerCountItem.setPrice(subtotal);
                        pricePerCountItem.setAgeGroup(partyMixItem.getAgeGroup());
                        pricePerCountItem.setAgeGroupText(Intrinsics.areEqual(partyMixItem.getAgeGroup().name(), TicketCommerceConstants.ADULT) ? this.couchbaseResourceManager.getPriceSummaryString(CouchbaseResourceConstants.ADULT_PRICE_PER_TICKET) : this.couchbaseResourceManager.getPriceSummaryString(CouchbaseResourceConstants.CHILD_PRICE_PER_TICKET));
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str = String.format(TicketCommerceConstants.TWO_DECIMALS, Arrays.copyOf(new Object[]{subtotal}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        String ageGroupText = pricePerCountItem.getAgeGroupText();
                        Intrinsics.checkNotNullExpressionValue(ageGroupText, "getAgeGroupText(...)");
                        pricePerCountItem.setAgeGroupText(StringsKt.replace$default(ageGroupText, TicketCommerceConstants.PRICE_PER_TICKET, str, false, 4, (Object) null));
                        pricePerCountItem.setCount(partyMixItem.getValue());
                        pricePerCountItem.setContentDescription(getPricePerCountAccessibilityText(pricePerCountItem));
                    }
                }
            }
            KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView3 != null) {
                kTicketConfigurationView3.updateSelectedTicketPricePerCount(pricePerCountItems);
            }
        } else {
            KTicketConfigurationView kTicketConfigurationView4 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView4 != null) {
                kTicketConfigurationView4.removeSelectedTicketPricePerCount();
            }
        }
        KTicketConfigurationView kTicketConfigurationView5 = (KTicketConfigurationView) this.view;
        if ((kTicketConfigurationView5 != null ? kTicketConfigurationView5.getCurrentSelectionSubtotalItem() : null) != null) {
            updateCurrentSelectionSubtotal();
        } else if (iCalculatePartyItemsSum > 0) {
            addCurrentSelectionSubtotal();
        }
    }

    private final void updateSubtotal(int partyMix) {
        KTicketConfigurationView kTicketConfigurationView;
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        SubtotalItem subtotalItem = kTicketConfigurationView2 != null ? kTicketConfigurationView2.getSubtotalItem() : null;
        if (subtotalItem == null || !subtotalItem.isVisible()) {
            addSubtotal();
            KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
            subtotalItem = kTicketConfigurationView3 != null ? kTicketConfigurationView3.getSubtotalItem() : null;
        }
        if (partyMix != 0) {
            BigDecimal bigDecimalCalculateSubtotal = calculateSubtotal();
            if (subtotalItem != null) {
                subtotalItem.setFormattedSubtotal(PriceUtils.formatCurrency(bigDecimalCalculateSubtotal, this.locale));
            }
            if (subtotalItem != null) {
                subtotalItem.setVisible(true);
            }
        } else if (subtotalItem != null) {
            subtotalItem.setVisible(false);
        }
        if (subtotalItem == null || (kTicketConfigurationView = (KTicketConfigurationView) this.view) == null) {
            return;
        }
        kTicketConfigurationView.updateSubtotal(subtotalItem);
    }

    private final void updateTax(int partyMix) {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        TaxItem taxItem = kTicketConfigurationView != null ? kTicketConfigurationView.getTaxItem() : null;
        if (partyMix == 0) {
            KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView2 != null) {
                kTicketConfigurationView2.removeTax();
                return;
            }
            return;
        }
        BigDecimal bigDecimalCalculateTax = calculateTax();
        if (taxItem != null) {
            taxItem.setTax(bigDecimalCalculateTax);
            KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView3 != null) {
                kTicketConfigurationView3.updateTax();
                return;
            }
            return;
        }
        TaxItem taxItem2 = new TaxItem(bigDecimalCalculateTax, this.couchbaseResourceManager.getPriceSummaryString(CouchbaseResourceConstants.TAX_LABEL));
        KTicketConfigurationView kTicketConfigurationView4 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView4 != null) {
            kTicketConfigurationView4.addDividingLine();
        }
        KTicketConfigurationView kTicketConfigurationView5 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView5 != null) {
            kTicketConfigurationView5.addTax(taxItem2);
        }
    }

    private final void updateTicketTypeSelection() {
        TicketTypeWithParksItem ticketTypeWithParksItemAddTicketTypeWithParks;
        KTicketConfigurationView kTicketConfigurationView;
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null) {
            kTicketConfigurationView2.removeSelectTicketTypeInfo();
        }
        if (this.numberOfDaysSelected == 1) {
            KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView3 == null || kTicketConfigurationView3.getTicketTypeWithParks() == null || (ticketTypeWithParksItemAddTicketTypeWithParks = updateTicketTypeWithParks()) == null) {
                ticketTypeWithParksItemAddTicketTypeWithParks = addTicketTypeWithParks();
            }
            if (ticketTypeWithParksItemAddTicketTypeWithParks == null && (kTicketConfigurationView = (KTicketConfigurationView) this.view) != null) {
                kTicketConfigurationView.removeSelectTicketTypeWithParks();
            }
        } else {
            KTicketConfigurationView kTicketConfigurationView4 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView4 != null) {
                kTicketConfigurationView4.removeSelectTicketTypeWithParks();
            }
            ticketTypeWithParksItemAddTicketTypeWithParks = null;
        }
        updateTicketTypes(ticketTypeWithParksItemAddTicketTypeWithParks);
        addSelectTicketTypeInfo();
    }

    private final TicketTypeWithParksItem updateTicketTypeWithParks() {
        Object next;
        TicketTypeWithParksItem ticketTypeWithParksItem = hasParkSpecificTickets() ? getTicketTypeWithParksItem() : null;
        boolean z = false;
        boolean z2 = (this.numberOfDaysSelected != 1 || ticketTypeWithParksItem == null || this.allParksOnStopSale) ? false : true;
        TicketTypeWithParksItem ticketTypeWithParksItem2 = z2 ? ticketTypeWithParksItem : null;
        if (ticketTypeWithParksItem != null) {
            Iterator<T> it = ticketTypeWithParksItem.getParkItemList().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ParkItem) next).getFacilityId(), this.persistedParkFacilityId));
            ParkItem parkItem = (ParkItem) next;
            if (parkItem != null) {
                parkItem.setSelected(z2 && parkItem.isEligible());
                if (!parkItem.isEligible() || !z2) {
                    this.persistedParkFacilityId = null;
                    parkItem.setSelected(false);
                }
            }
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView != null) {
                if (parkItem != null && parkItem.isSelected()) {
                    z = true;
                }
                kTicketConfigurationView.updateTicketTypeWithParks(ticketTypeWithParksItem, z);
            }
        }
        return ticketTypeWithParksItem2;
    }

    private final void updateTicketTypes(TicketTypeWithParksItem ticketTypeWithParksItem) {
        Object next;
        final boolean z = this.persistedParkFacilityId != null;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List listSorted = CollectionsKt.sorted(getTicketTypes(this.sellableProducts));
        objectRef.element = listSorted;
        Iterator it = listSorted.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((TicketTypeItem) next).getProductAddOn(), TicketCommerceConstants.TICKET_KEY));
        final TicketTypeItem ticketTypeItem = (TicketTypeItem) next;
        if (ticketTypeWithParksItem != null) {
            Iterable iterable = (Iterable) objectRef.element;
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!Intrinsics.areEqual(((TicketTypeItem) obj).getProductAddOn(), TicketCommerceConstants.TICKET_KEY)) {
                    arrayList.add(obj);
                }
            }
            objectRef.element = arrayList;
        } else {
            new Function0() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.n
                public final Object invoke() {
                    return KConfigureTicketsPresenter.updateTicketTypes$lambda$2(z, ticketTypeItem, this);
                }
            };
        }
        SelectTicketTypeItem selectTicketTypeItem = new SelectTicketTypeItem((List) objectRef.element);
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.updateTicketTypes(selectTicketTypeItem);
        }
        for (TicketTypeItem ticketTypeItem2 : (Iterable) objectRef.element) {
            if (!ticketTypeItem2.getIsEligible()) {
                ticketTypeItem2.setSelected(false);
            }
        }
        if (((List) objectRef.element).size() == 1) {
            onTicketTypeSelected((TicketTypeItem) ((List) objectRef.element).get(0));
            ((TicketTypeItem) ((List) objectRef.element).get(0)).setSelected(((TicketTypeItem) ((List) objectRef.element).get(0)).getIsEligible());
        }
        trackTicketSelectionLoadState((List) objectRef.element, ticketTypeWithParksItem != null ? ticketTypeWithParksItem.getParkItemList() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateTicketTypes$lambda$2(boolean z, TicketTypeItem ticketTypeItem, KConfigureTicketsPresenter kConfigureTicketsPresenter) {
        if (z) {
            if (ticketTypeItem != null) {
                ticketTypeItem.setSelected(ticketTypeItem.getIsEligible());
            }
            if (ticketTypeItem == null || !ticketTypeItem.getIsEligible()) {
                kConfigureTicketsPresenter.persistedParkFacilityId = null;
            }
        }
        if (kConfigureTicketsPresenter.numberOfDaysSelected == 1 && ticketTypeItem != null) {
            ticketTypeItem.setDescription(kConfigureTicketsPresenter.configureTicketsInteractor.get1DayParkDescription());
        }
        return Unit.INSTANCE;
    }

    public final void fetchData(@Nullable String affiliation, @Nullable String productTypeId) {
        if (this.view != 0) {
            if (!this.ticketSalesAvailability.isTicketSalesAvailable()) {
                KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView != null) {
                    kTicketConfigurationView.navigateToBrowser(TicketCommerceConstants.DISNEY_HOLIDAYS_URL);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableTicketSales"), Boolean.FALSE)) {
                KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView2 != null) {
                    kTicketConfigurationView2.navigateToSalesDownScreen();
                    return;
                }
                return;
            }
            if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionCodeForTicketSalesAndroid"), false)) {
                KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView3 != null) {
                    kTicketConfigurationView3.navigateToSalesDownScreen();
                    return;
                }
                return;
            }
            KTicketConfigurationView kTicketConfigurationView4 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView4 != null) {
                kTicketConfigurationView4.showGeneralLoader();
            }
            this.productResponseCompleted = false;
            this.heroImageLoaded = false;
            KConfigureTicketsInteractor kConfigureTicketsInteractor = this.configureTicketsInteractor;
            BV bv = this.view;
            Intrinsics.checkNotNull(bv);
            kConfigureTicketsInteractor.fetchHeroImage(((KTicketConfigurationView) bv).getResolution());
            this.configureTicketsInteractor.fetchData(affiliation, productTypeId);
        }
    }

    @NotNull
    public final String getProductString$ticket_commerce_ui_release() {
        List<PartyMixItem> partyMixItemList = this.configureTicketsInteractor.getConfigureTicketSelection().getPartyMixItemList();
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNull(partyMixItemList);
        for (PartyMixItem partyMixItem : partyMixItemList) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(TicketCommerceConstants.PRODUCT_STRING_JOINER_TIX);
            sb.append(TicketCommerceConstants.PRODUCT_STRING_JOINER_SEMI_COLON);
            sb.append(partyMixItem.getSku());
            sb.append(TicketCommerceConstants.PRODUCT_STRING_JOINER_SEMI_COLON);
            sb.append(partyMixItem.getValue());
            sb.append(TicketCommerceConstants.PRODUCT_STRING_JOINER_SEMI_COLON);
            Intrinsics.checkNotNull(partyMixItem);
            sb.append(getIndividualPartyMixItemTotal(partyMixItem));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean hasSeasonalPassFeature() {
        List<DayInformation> dayInformationList;
        DayInformation dayInformation;
        Iterator<T> it = this.sellableProducts.iterator();
        boolean z = false;
        while (it.hasNext()) {
            ProductInformation productInformation = ((SellableProduct) it.next()).getProductInformationList().get(0);
            if (productInformation != null && (dayInformationList = productInformation.getDayInformationList()) != null && (dayInformation = dayInformationList.get(0)) != null && dayInformation.getFeatureIds().contains(TicketCommerceConstants.SEASONAL_PASS_FEATURE)) {
                z = true;
            }
        }
        return z;
    }

    public final void init(@Nullable String affiliation, @Nullable String productTypeId) {
        this.affiliation = affiliation;
        this.productTypeId = productTypeId;
        this.persistedPartyMixList = null;
        this.persistedParkFacilityId = null;
        this.persistedTicketTypeAddon = null;
        if (!needsToQueue()) {
            this.isQueued = false;
            fetchData(affiliation, productTypeId);
            return;
        }
        if (this.isQueued) {
            return;
        }
        this.productResponseCompleted = false;
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.showGeneralLoader();
        }
        this.isQueued = true;
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null) {
            kTicketConfigurationView2.initializeQueueIt();
        }
    }

    public final void loadNumberOfDays() {
        SectionContent sectionContent;
        SectionContent sectionContent2;
        BV bv = this.view;
        if (bv != 0) {
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) bv;
            if ((kTicketConfigurationView != null ? kTicketConfigurationView.getNumberOfDaysTitleAndDescription() : null) == null) {
                HeaderTitleNumberOfDaysItem headerTitleNumberOfDaysItem = new HeaderTitleNumberOfDaysItem();
                GeneralDynamicDescription generalDynamicDescription = new GeneralDynamicDescription();
                Map<String, SectionContent> mobileContent = this.configureTicketsInteractor.getMobileContent();
                generalDynamicDescription.setDescription((mobileContent == null || (sectionContent2 = mobileContent.get(TicketCommerceConstants.NUM_DAYS_CONTENT_KEY)) == null) ? null : sectionContent2.getDescription());
                headerTitleNumberOfDaysItem.setNumOfDaysDescription(generalDynamicDescription);
                Map<String, SectionContent> mobileContent2 = this.configureTicketsInteractor.getMobileContent();
                headerTitleNumberOfDaysItem.setTitle((mobileContent2 == null || (sectionContent = mobileContent2.get(TicketCommerceConstants.NUM_DAYS_CONTENT_KEY)) == null) ? null : sectionContent.getTitle());
                List<DayInformation> dayInformationList = this.configureTicketsInteractor.getDayInformationList();
                if (!com.disney.wdpro.commons.utils.d.a(dayInformationList)) {
                    DayInformation dayInformation = dayInformationList.get(0);
                    Intrinsics.checkNotNull(dayInformation);
                    int dayNumber = dayInformation.getDayNumber();
                    DayInformation dayInformation2 = dayInformationList.get(dayInformationList.size() - 1);
                    Intrinsics.checkNotNull(dayInformation2);
                    int dayNumber2 = dayInformation2.getDayNumber();
                    KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
                    headerTitleNumberOfDaysItem.setAnnounceAccessibilityContent(kTicketConfigurationView2 != null ? kTicketConfigurationView2.getAccessibilitySelectNumberOfDays(dayInformationList.size(), dayNumber, dayNumber2) : null);
                }
                headerTitleNumberOfDaysItem.setViewType(RecyclerViewConstants.NUMBER_OF_DAYS_TITLE_AND_DESCRIPTION);
                headerTitleNumberOfDaysItem.setAnimationShown(false);
                KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView3 != null) {
                    kTicketConfigurationView3.setTitleAndDescription(headerTitleNumberOfDaysItem);
                }
            }
        }
    }

    public final void loadTicketTypeAndBelowViews() {
        ParkItem selectedParkItem;
        KTicketConfigurationView kTicketConfigurationView;
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        String facilityId = null;
        if ((kTicketConfigurationView2 != null ? kTicketConfigurationView2.getSelectTicketType() : null) == null) {
            if (!hasSeasonalPassFeature()) {
                addNoMarginDividingLine();
            }
            addTicketTypeSelection();
        } else {
            updateTicketTypeSelection();
            if (hasTicketTypeSelected() || hasParkSelected()) {
                KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView3 != null && (selectedParkItem = kTicketConfigurationView3.getSelectedParkItem()) != null) {
                    facilityId = selectedParkItem.getFacilityId();
                }
                addViewsBelowTicketTypeSelection(facilityId);
            } else {
                KTicketConfigurationView kTicketConfigurationView4 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView4 != null) {
                    kTicketConfigurationView4.removeViewsBelowTicketTypes();
                }
            }
        }
        KTicketConfigurationView kTicketConfigurationView5 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView5 == null || kTicketConfigurationView5.isAccessibilityOn() || (kTicketConfigurationView = (KTicketConfigurationView) this.view) == null) {
            return;
        }
        kTicketConfigurationView.scrollToSelectTicketType();
    }

    public final void onCalendarDateSelected(@Nullable final Calendar calendar) {
        CalendarItem calendarItem;
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        this.oldDateSelected = (kTicketConfigurationView == null || (calendarItem = kTicketConfigurationView.getCalendarItem()) == null) ? null : calendarItem.getSelectedDate();
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        if (calendarDelegate != null) {
            calendarDelegate.onCalendarDateSelected(calendar, new CalendarDelegateImpl.ScreenListener() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.KConfigureTicketsPresenter.onCalendarDateSelected.1
                @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl.ScreenListener
                public void onRefreshWithCalendar() {
                    KTicketConfigurationView kTicketConfigurationView2;
                    CalendarItem calendarItem2;
                    BV bv = KConfigureTicketsPresenter.this.view;
                    if (bv != 0) {
                        KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) bv;
                        if ((kTicketConfigurationView3 != null ? kTicketConfigurationView3.getCalendarItem() : null) != null && (kTicketConfigurationView2 = (KTicketConfigurationView) KConfigureTicketsPresenter.this.view) != null && (calendarItem2 = kTicketConfigurationView2.getCalendarItem()) != null) {
                            calendarItem2.setSelectedDate(calendar);
                        }
                        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = KConfigureTicketsPresenter.this.analyticsManager;
                        if (kConfigureTicketsAnalyticsManager != null) {
                            BV bv2 = KConfigureTicketsPresenter.this.view;
                            Intrinsics.checkNotNull(bv2);
                            DayItem selectedDayItem = ((KTicketConfigurationView) bv2).getSelectedDayItem();
                            Intrinsics.checkNotNull(selectedDayItem);
                            int numberOfDays = selectedDayItem.getNumberOfDays();
                            CalendarDelegate calendarDelegate2 = KConfigureTicketsPresenter.this.calendarDelegate;
                            Intrinsics.checkNotNull(calendarDelegate2);
                            int calendarWindow = calendarDelegate2.getCalendarWindow();
                            CalendarDelegate calendarDelegate3 = KConfigureTicketsPresenter.this.calendarDelegate;
                            Intrinsics.checkNotNull(calendarDelegate3);
                            kConfigureTicketsAnalyticsManager.trackCalendarSelectDateAction(numberOfDays, calendarWindow, calendarDelegate3.getStringCurrentCalendar());
                        }
                        KConfigureTicketsPresenter.this.refreshScreenWithCalendarView();
                    }
                }

                @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl.ScreenListener
                public void onRefreshWithoutCalendar() {
                    KTicketConfigurationView kTicketConfigurationView2;
                    CalendarItem calendarItem2;
                    BV bv = KConfigureTicketsPresenter.this.view;
                    if (bv != 0) {
                        KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) bv;
                        if ((kTicketConfigurationView3 != null ? kTicketConfigurationView3.getCalendarItem() : null) != null && (kTicketConfigurationView2 = (KTicketConfigurationView) KConfigureTicketsPresenter.this.view) != null && (calendarItem2 = kTicketConfigurationView2.getCalendarItem()) != null) {
                            calendarItem2.setSelectedDate(calendar);
                        }
                        KConfigureTicketsPresenter.this.refreshScreenWithoutCalendarView();
                    }
                }
            });
        }
        if (this.hasScrolledToCalendar) {
            return;
        }
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null) {
            kTicketConfigurationView2.scrollToCalendar();
        }
        this.hasScrolledToCalendar = true;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:58:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x014b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0159  */
    /* JADX WARN: Code duplicated, block: B:65:0x0162  */
    @Subscribe
    public final void onCalendarResponse(@NotNull CalendarInteractor.PriceCalendarResponseEvent priceCalendarResponseEvent) {
        KTicketConfigurationView kTicketConfigurationView;
        DayItem selectedDayItem;
        KTicketConfigurationView kTicketConfigurationView2;
        KTicketConfigurationView kTicketConfigurationView3;
        KTicketConfigurationView kTicketConfigurationView4;
        DayItem selectedDayItem2;
        Intrinsics.checkNotNullParameter(priceCalendarResponseEvent, "priceCalendarResponseEvent");
        this.crashHelper.trackTimedActionEnd("PricingCalendar");
        BV bv = this.view;
        Intrinsics.checkNotNull(bv);
        CalendarItem calendarItem = ((KTicketConfigurationView) bv).getCalendarItem();
        int numOfDays = priceCalendarResponseEvent.getNumOfDays();
        Calendar startDate = priceCalendarResponseEvent.getStartDate();
        Calendar endDate = priceCalendarResponseEvent.getEndDate();
        if (priceCalendarResponseEvent.isSuccess()) {
            KTicketConfigurationView kTicketConfigurationView5 = (KTicketConfigurationView) this.view;
            if ((kTicketConfigurationView5 != null ? kTicketConfigurationView5.getSelectedDayItem() : null) != null) {
                if (calendarItem != null) {
                    calendarItem.setShouldSetMaxDate(true);
                    CalendarDelegate calendarDelegate = this.calendarDelegate;
                    Intrinsics.checkNotNull(calendarDelegate);
                    Calendar maxCalendarDate = calendarDelegate.getMaxCalendarDate();
                    Intrinsics.checkNotNullExpressionValue(maxCalendarDate, "getMaxCalendarDate(...)");
                    this.maxCalendarDate = maxCalendarDate;
                    calendarItem.setMaxCalendarDate(maxCalendarDate);
                    if (this.dateNow.after(this.maxCalendarDate)) {
                        calendarItem.setFailedMonth(numOfDays, startDate, endDate);
                    } else {
                        calendarItem.setLoadedMonth(numOfDays, startDate, endDate);
                    }
                }
                CalendarDelegate calendarDelegate2 = this.calendarDelegate;
                Intrinsics.checkNotNull(calendarDelegate2);
                if (calendarDelegate2.isContentMissing() && calendarItem != null) {
                    calendarItem.setFailedMonth(numOfDays, startDate, endDate);
                }
                KTicketConfigurationView kTicketConfigurationView6 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView6 != null && (selectedDayItem2 = kTicketConfigurationView6.getSelectedDayItem()) != null && numOfDays == selectedDayItem2.getNumberOfDays()) {
                    updateCalendarPriceCellMap();
                }
            }
        } else if (calendarItem != null && (kTicketConfigurationView = (KTicketConfigurationView) this.view) != null && (selectedDayItem = kTicketConfigurationView.getSelectedDayItem()) != null && numOfDays == selectedDayItem.getNumberOfDays()) {
            CalendarDelegate calendarDelegate3 = this.calendarDelegate;
            Intrinsics.checkNotNull(calendarDelegate3);
            if (!calendarItem.isMonthLoaded(numOfDays, calendarDelegate3.getCurrentVisibleMonth().getTime()) || !calendarItem.isMonthLoaded(numOfDays, startDate.getTime())) {
                if (priceCalendarResponseEvent.getThrowable() == null || !(priceCalendarResponseEvent.getThrowable() instanceof i0)) {
                    calendarItem.setFailedMonth(numOfDays, startDate, endDate);
                    kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
                    if (kTicketConfigurationView2 != null) {
                        Throwable throwable = priceCalendarResponseEvent.getThrowable();
                        Intrinsics.checkNotNullExpressionValue(throwable, "getThrowable(...)");
                        kTicketConfigurationView2.showErrorBanner(throwable);
                    }
                } else {
                    i0 throwable2 = priceCalendarResponseEvent.getThrowable();
                    Intrinsics.checkNotNull(throwable2, "null cannot be cast to non-null type com.disney.wdpro.httpclient.UnSuccessStatusException");
                    if (throwable2.getStatusCode() == 500) {
                        calendarItem.setLoadedMonth(numOfDays, startDate, endDate);
                        calendarItem.endLoading();
                        KTicketConfigurationView kTicketConfigurationView7 = (KTicketConfigurationView) this.view;
                        if (kTicketConfigurationView7 != null) {
                            kTicketConfigurationView7.updateCalendar();
                        }
                    } else {
                        calendarItem.setFailedMonth(numOfDays, startDate, endDate);
                        kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
                        if (kTicketConfigurationView2 != null) {
                            Throwable throwable3 = priceCalendarResponseEvent.getThrowable();
                            Intrinsics.checkNotNullExpressionValue(throwable3, "getThrowable(...)");
                            kTicketConfigurationView2.showErrorBanner(throwable3);
                        }
                    }
                }
            }
        }
        if (calendarItem == null || calendarItem.getSelectedDate() == null || this.calendarDelegate.getCurrentCalendar() == null || calendarItem.getPriceCellMap().get(this.calendarDelegate.getCurrentCalendar()) == null) {
            if (calendarItem != null) {
                calendarItem.setClearSelection(true);
            }
            this.calendarDelegate.clearCurrentCalendar();
            kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView3 != null) {
                kTicketConfigurationView3.removeViewsBelowCalendar();
            }
            kTicketConfigurationView4 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView4 != null) {
                kTicketConfigurationView4.removeCalendarErrorDrawer();
            }
        } else {
            String formattedPricePerDay = calendarItem.getPriceCellMap().get(this.calendarDelegate.getCurrentCalendar()).getFormattedPricePerDay();
            Intrinsics.checkNotNullExpressionValue(formattedPricePerDay, "getFormattedPricePerDay(...)");
            if (StringsKt.contains$default("StopSale", formattedPricePerDay, false, 2, (Object) null)) {
                if (calendarItem != null) {
                    calendarItem.setClearSelection(true);
                }
                this.calendarDelegate.clearCurrentCalendar();
                kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView3 != null) {
                    kTicketConfigurationView3.removeViewsBelowCalendar();
                }
                kTicketConfigurationView4 = (KTicketConfigurationView) this.view;
                if (kTicketConfigurationView4 != null) {
                    kTicketConfigurationView4.removeCalendarErrorDrawer();
                }
            } else {
                onCalendarDateSelected(calendarItem.getSelectedDate());
            }
        }
        int numDaysBetween = (CalendarUtils.getNumDaysBetween(endDate.getTime(), startDate.getTime()) + 1) - this.unavailableDates.size();
        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = this.analyticsManager;
        if (kConfigureTicketsAnalyticsManager != null) {
            kConfigureTicketsAnalyticsManager.trackCalendarLoadsState(this.numberOfDaysSelected, numDaysBetween);
        }
        KTicketConfigurationView kTicketConfigurationView8 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView8 != null) {
            kTicketConfigurationView8.updateCalendar();
        }
    }

    public final void onChangedMonth(@Nullable Calendar calendar) {
        CalendarItem calendarItem;
        BV bv = this.view;
        if (bv != 0) {
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) bv;
            if ((kTicketConfigurationView != null ? kTicketConfigurationView.getCalendarItem() : null) == null || calendar == null || CalendarUtils.isSameDate(this.dateNow, this.maxCalendarDate) || this.dateNow.after(this.maxCalendarDate)) {
                return;
            }
            KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
            DayItem selectedDayItem = kTicketConfigurationView2 != null ? kTicketConfigurationView2.getSelectedDayItem() : null;
            Intrinsics.checkNotNull(selectedDayItem);
            CalendarParams.Builder builderWithCalendar = CalendarParams.newBuilder().withNumberOfDays(selectedDayItem.getNumberOfDays()).withCalendar(calendar);
            BV bv2 = this.view;
            Intrinsics.checkNotNull(bv2);
            CalendarParams calendarParamsBuild = builderWithCalendar.withCalendarItem(((KTicketConfigurationView) bv2).getCalendarItem()).withSellableProduct(this.sellableProduct).withFpAvailability(false).build();
            KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView3 != null && (calendarItem = kTicketConfigurationView3.getCalendarItem()) != null) {
                calendarItem.setShouldSetDate(false);
            }
            CalendarDelegate calendarDelegate = this.calendarDelegate;
            if (calendarDelegate != null) {
                calendarDelegate.loadMonthData(calendarParamsBuild, new CalendarDelegateImpl.ChangeMonthListener() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.o
                    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl.ChangeMonthListener
                    public final void onChangeMonth() {
                        KConfigureTicketsPresenter.onChangedMonth$lambda$0(this.a);
                    }
                });
            }
        }
    }

    public final void onContinueButtonSelected() {
        ProductInformation productInformation;
        ParkItem selectedParkItem;
        DayItem selectedDayItem;
        HeaderTitleAndDescriptionItem selectedTicketNameAndValidDate;
        List<ProductInformation> productInformationList;
        Object next;
        if (this.view == 0) {
            return;
        }
        CalendarParams calendarParamsBuild = CalendarParams.newBuilder().withNumberOfDays(this.numberOfDaysSelected).withPartyMixItems(filterPartyMixItemList()).withTax(calculateTax()).withSubtotal(calculateCurrentSelectionSubtotal()).withSellableProduct(this.configureTicketsInteractor.getSellableProduct()).withFpAvailability(false).build();
        SellableProduct sellableProduct = this.sellableProduct;
        String facilityId = null;
        if (sellableProduct == null || (productInformationList = sellableProduct.getProductInformationList()) == null) {
            productInformation = null;
        } else {
            Iterator<T> it = productInformationList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ProductInformation) next).getAgeGroup() != AgeGroup.ADULT);
            productInformation = (ProductInformation) next;
        }
        CalendarPricing calendarPricing = productInformation != null ? getCalendarPricing(productInformation) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (PartyMixItem partyMixItem : calendarParamsBuild.getPartyMixItemList()) {
            linkedHashMap.put(partyMixItem.getProductInstanceId(), partyMixItem.getProductInstanceId());
        }
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        String title = (kTicketConfigurationView == null || (selectedTicketNameAndValidDate = kTicketConfigurationView.getSelectedTicketNameAndValidDate()) == null) ? null : selectedTicketNameAndValidDate.getTitle();
        String validityStartDate = calendarPricing != null ? calendarPricing.getValidityStartDate() : null;
        String validityEndDate = calendarPricing != null ? calendarPricing.getValidityEndDate() : null;
        KConfigureTicketsInteractor kConfigureTicketsInteractor = this.configureTicketsInteractor;
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        Integer numValueOf = (kTicketConfigurationView2 == null || (selectedDayItem = kTicketConfigurationView2.getSelectedDayItem()) == null) ? null : Integer.valueOf(selectedDayItem.getNumberOfDays());
        KTicketConfigurationView kTicketConfigurationView3 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView3 != null && (selectedParkItem = kTicketConfigurationView3.getSelectedParkItem()) != null) {
            facilityId = selectedParkItem.getFacilityId();
        }
        ProductInfoHelper productInfoHelper = new ProductInfoHelper(title, validityStartDate, validityEndDate, false, linkedHashMap, kConfigureTicketsInteractor.getProductInstanceId(numValueOf, facilityId), this.configureTicketsInteractor.getIsVariablePricing(this.numberOfDaysSelected), this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForPeachAndroid"), false));
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        if (calendarDelegate != null) {
            calendarDelegate.setupSelectedTicket(calendarParamsBuild, new CalendarDelegateImpl.SelectedTicketListener() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.KConfigureTicketsPresenter.onContinueButtonSelected.1
                @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl.SelectedTicketListener
                public void onError() {
                    KTicketConfigurationView kTicketConfigurationView4 = (KTicketConfigurationView) KConfigureTicketsPresenter.this.view;
                    if (kTicketConfigurationView4 != null) {
                        kTicketConfigurationView4.showErrorBanner(new Throwable("The current date Selected is missing either the startDate or the endDate"));
                    }
                }

                @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl.SelectedTicketListener
                public void onSelectedFlexTicket(ConfigureTicketSelection configureTicketSelection) {
                    Intrinsics.checkNotNullParameter(configureTicketSelection, "configureTicketSelection");
                    KConfigureTicketsPresenter.this.navigateToNextScreen(configureTicketSelection);
                }

                @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl.SelectedTicketListener
                public void onSelectedTicket(ConfigureTicketSelection configureTicketSelection) {
                    Intrinsics.checkNotNullParameter(configureTicketSelection, "configureTicketSelection");
                    KConfigureTicketsPresenter.this.navigateToNextScreen(configureTicketSelection);
                }
            }, this.ticketCommerceConfiguration.getThemePark(), productInfoHelper);
        }
    }

    @Subscribe
    public final void onHeroImageEvent(@NotNull KConfigureTicketsInteractor.KTicketSalesHeroImageEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.crashHelper.trackTimedActionEnd("HeroImages");
        if (this.heroImageLoaded) {
            return;
        }
        boolean z = event.isSuccess() && !y.b((String) event.getPayload());
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.displayImageHeader(new HeaderImageItem(z ? (String) event.getPayload() : null, kTicketConfigurationView.getHeaderPlaceholderResource()));
            if (!this.productResponseCompleted) {
                kTicketConfigurationView.hideGeneralLoader();
                kTicketConfigurationView.showDefaultLoader();
            }
            this.heroImageLoaded = true;
            kTicketConfigurationView.scrollToTop();
        }
    }

    public final void onImportantDetailsSelected() {
        CalendarDate startCalendarDate;
        DayItem selectedDayItem;
        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = this.analyticsManager;
        if (kConfigureTicketsAnalyticsManager != null) {
            kConfigureTicketsAnalyticsManager.trackSeeImportantDetailsAction();
        }
        ImportantDetailsData.Builder builder = new ImportantDetailsData.Builder();
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        Date productSpecificEndDateFromCalendar = null;
        if (calendarDelegate != null) {
            BV bv = this.view;
            Intrinsics.checkNotNull(bv);
            DayItem selectedDayItem2 = ((KTicketConfigurationView) bv).getSelectedDayItem();
            Intrinsics.checkNotNull(selectedDayItem2);
            startCalendarDate = calendarDelegate.getStartCalendarDate(selectedDayItem2.getNumberOfDays());
        } else {
            startCalendarDate = null;
        }
        CalendarDelegate calendarDelegate2 = this.calendarDelegate;
        if (calendarDelegate2 != null) {
            KConfigureTicketsInteractor kConfigureTicketsInteractor = this.configureTicketsInteractor;
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
            productSpecificEndDateFromCalendar = calendarDelegate2.getProductSpecificEndDateFromCalendar(KConfigureTicketsInteractor.getProductInstanceId$default(kConfigureTicketsInteractor, (kTicketConfigurationView == null || (selectedDayItem = kTicketConfigurationView.getSelectedDayItem()) == null) ? null : Integer.valueOf(selectedDayItem.getNumberOfDays()), null, 2, null), this.numberOfDaysSelected);
        }
        if (startCalendarDate != null) {
            builder.setStartDate(startCalendarDate.getStartDate()).setEndDate(productSpecificEndDateFromCalendar);
        }
        BV bv2 = this.view;
        Intrinsics.checkNotNull(bv2);
        DayItem selectedDayItem3 = ((KTicketConfigurationView) bv2).getSelectedDayItem();
        Intrinsics.checkNotNull(selectedDayItem3);
        ImportantDetailsData.Builder numberOfDays = builder.setNumberOfDays(selectedDayItem3.getNumberOfDays());
        TicketSalesContentData ticketSalesContentData = this.ticketSalesContentData;
        Intrinsics.checkNotNull(ticketSalesContentData);
        numberOfDays.setMobilePolicyMap(ticketSalesContentData.getMobilePolicyMap());
        KConfigureTicketsInteractor kConfigureTicketsInteractor2 = this.configureTicketsInteractor;
        ImportantDetailsData importantDetailsDataBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(importantDetailsDataBuild, "build(...)");
        List<? extends ImportantDetails> importantDetails = kConfigureTicketsInteractor2.getImportantDetails(importantDetailsDataBuild);
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null) {
            kTicketConfigurationView2.navigateToImportantDetails(this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.IMPORTANT_DETAILS_HEADERS), importantDetails);
        }
    }

    public final void onItemPickerValueChanged(@NotNull PartyMixItem item, int value) {
        Object next;
        Intrinsics.checkNotNullParameter(item, "item");
        item.setValue(value);
        int iCalculatePartyItemsSum = calculatePartyItemsSum();
        int partyMixerMaxValue = this.configureTicketsInteractor.getPartyMixerMaxValue();
        if (iCalculatePartyItemsSum >= partyMixerMaxValue) {
            if (iCalculatePartyItemsSum > partyMixerMaxValue) {
                item.setValue(calculatePartyMixOffset(item));
            }
            updatePartyMix(false);
        }
        enablePartyMixAlert(iCalculatePartyItemsSum >= partyMixerMaxValue);
        if (!item.isEnabled() && iCalculatePartyItemsSum < partyMixerMaxValue) {
            updatePartyMix(true);
        }
        List<PartyMixItem> list = this.persistedPartyMixList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((PartyMixItem) next).getAgeGroup() != item.getAgeGroup());
            PartyMixItem partyMixItem = (PartyMixItem) next;
            if (partyMixItem != null) {
                partyMixItem.setValue(item.getValue());
            }
        }
        updateSelectedTicketPricePerCount();
        updateTax(iCalculatePartyItemsSum);
        updateSubtotal(iCalculatePartyItemsSum);
        updateContinueButton(iCalculatePartyItemsSum);
    }

    public final void onLearnMoreClicked(@NotNull TicketTypeItem ticketTypeItem) {
        Object next;
        Intrinsics.checkNotNullParameter(ticketTypeItem, "ticketTypeItem");
        Iterator<T> it = this.sellableProducts.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SellableProduct) next).getProductKey().getAddOn(), ticketTypeItem.getProductAddOn()));
        SellableProduct sellableProduct = (SellableProduct) next;
        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = this.analyticsManager;
        if (kConfigureTicketsAnalyticsManager != null) {
            int i = this.numberOfDaysSelected;
            CalendarDelegate calendarDelegate = this.calendarDelegate;
            Integer numValueOf = calendarDelegate != null ? Integer.valueOf(calendarDelegate.getCalendarWindow()) : null;
            CalendarDelegate calendarDelegate2 = this.calendarDelegate;
            kConfigureTicketsAnalyticsManager.trackLearnMoreClickAction(i, numValueOf, calendarDelegate2 != null ? calendarDelegate2.getStringCurrentCalendar() : null, analyticsTicketTypeLabelForSellableProduct(sellableProduct));
        }
    }

    public final void onLowestPricesSelected(@Nullable String link) {
        DayItem selectedDayItem;
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView == null || (selectedDayItem = kTicketConfigurationView.getSelectedDayItem()) == null) {
            return;
        }
        int numberOfDays = selectedDayItem.getNumberOfDays();
        kTicketConfigurationView.showLowestPriceMonthsScreen(getVisualLowestPriceMonths(numberOfDays), numberOfDays, link);
    }

    public final void onNumberOfDaysSelected(@NotNull DayItem dayItem) {
        Intrinsics.checkNotNullParameter(dayItem, "dayItem");
        this.oldNumberOfDaysSelected = Integer.valueOf(this.numberOfDaysSelected);
        int numberOfDays = dayItem.getNumberOfDays();
        this.numberOfDaysSelected = numberOfDays;
        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = this.analyticsManager;
        if (kConfigureTicketsAnalyticsManager != null) {
            kConfigureTicketsAnalyticsManager.trackSelectNumberOfDaysAction(numberOfDays);
        }
        if (this.configureTicketsInteractor.getIsVariablePricing(this.numberOfDaysSelected)) {
            setupCalendar();
        } else {
            loadTicketTypeAndBelowViews();
        }
    }

    public final void onParkSelected(@Nullable ParkItem parkItem) {
        Object next;
        List<PartyMixItem> partyMixItems;
        this.parkSelected = parkItem;
        Iterator<T> it = this.sellableProducts.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SellableProduct) next).getProductKey().getAddOn(), TicketCommerceConstants.TICKET_KEY));
        SellableProduct sellableProduct = (SellableProduct) next;
        this.sellableProduct = sellableProduct;
        this.configureTicketsInteractor.setSellableProduct(sellableProduct);
        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = this.analyticsManager;
        if (kConfigureTicketsAnalyticsManager != null) {
            int i = this.numberOfDaysSelected;
            CalendarDelegate calendarDelegate = this.calendarDelegate;
            Integer numValueOf = calendarDelegate != null ? Integer.valueOf(calendarDelegate.getCalendarWindow()) : null;
            CalendarDelegate calendarDelegate2 = this.calendarDelegate;
            String stringCurrentCalendar = calendarDelegate2 != null ? calendarDelegate2.getStringCurrentCalendar() : null;
            String strAnalyticsTicketTypeLabelForSellableProduct = analyticsTicketTypeLabelForSellableProduct(this.sellableProduct);
            ParkItem parkItem2 = this.parkSelected;
            kConfigureTicketsAnalyticsManager.trackParkSpecificTicketClickAction(i, numValueOf, stringCurrentCalendar, strAnalyticsTicketTypeLabelForSellableProduct, parkItem2 != null ? parkItem2.getPark() : null);
        }
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView == null || (partyMixItems = kTicketConfigurationView.getPartyMixItems()) == null || !partyMixItems.isEmpty()) {
            updateBasicScreen(parkItem != null ? parkItem.getFacilityId() : null);
        } else {
            addImportantDetailsTitle();
            addNoMarginDividingLine();
            setPartyMix(parkItem != null ? parkItem.getFacilityId() : null);
            int iCalculatePartyItemsSum = calculatePartyItemsSum();
            if (iCalculatePartyItemsSum > 0) {
                updateSelectedTicketAndTotal();
                updateContinueButton(iCalculatePartyItemsSum);
            }
        }
        this.persistedTicketTypeAddon = null;
        this.persistedParkFacilityId = parkItem != null ? parkItem.getFacilityId() : null;
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if ((kTicketConfigurationView2 == null || !kTicketConfigurationView2.isAccessibilityOn()) && !this.hasScrolledToPartyMix) {
            scrollToPartyMix();
            this.hasScrolledToPartyMix = true;
        }
    }

    public final void onQueueComplete() {
        this.isQueued = false;
        this.hasAlreadyQueued = true;
    }

    @Subscribe
    public final void onRelatedProductsResponse(@NotNull CheckoutBodyInteractor.RelationshipProductEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.crashHelper.trackTimedActionEnd("Relationships");
        if (event.isSuccess() && event.getPayload() != null) {
            goToUnifiedCheckout();
            return;
        }
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            Throwable throwable = event.getThrowable();
            Intrinsics.checkNotNullExpressionValue(throwable, "getThrowable(...)");
            kTicketConfigurationView.showErrorBanner(throwable);
        }
    }

    public final void onSelectNumberOfDaysAnimationEnd(@NotNull HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        Intrinsics.checkNotNullParameter(headerTitleAndDescriptionItem, "headerTitleAndDescriptionItem");
        BV bv = this.view;
        if (bv != 0) {
            Intrinsics.checkNotNull(bv);
            if (((KTicketConfigurationView) bv).getKeepGuestSelection()) {
                return;
            }
            NumberOfDaysItem numberOfDays = getNumberOfDays();
            DayItem dayItem = (numberOfDays.getDayItemList() == null || numberOfDays.getDayItemList().size() != 1) ? null : numberOfDays.getDayItemList().get(0);
            KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
            if (kTicketConfigurationView != null) {
                kTicketConfigurationView.setNumberOfDays(numberOfDays);
            }
            headerTitleAndDescriptionItem.setAnimationShown(true);
            if (dayItem != null) {
                dayItem.setSelected(true);
                DayItem dayItem2 = numberOfDays.getDayItemList().get(0);
                Intrinsics.checkNotNullExpressionValue(dayItem2, "get(...)");
                onNumberOfDaysSelected(dayItem2);
            }
            KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = this.analyticsManager;
            if (kConfigureTicketsAnalyticsManager != null) {
                kConfigureTicketsAnalyticsManager.trackSelectDaysRevealState(this.affiliation);
            }
        }
    }

    @Subscribe
    public final void onTicketListingEvent(@NotNull KConfigureTicketsInteractor.KTicketSalesResponseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.crashHelper.trackTimedActionEnd("ProductTypes");
        if (this.productResponseCompleted) {
            return;
        }
        this.productResponseCompleted = true;
        this.ticketSalesContentData = this.configureTicketsInteractor.getTicketSalesContentData();
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.hideLoader();
        }
        if (event.getPayload() == null || !event.isSuccess()) {
            Throwable throwable = event.getThrowable();
            Intrinsics.checkNotNullExpressionValue(throwable, "getThrowable(...)");
            showError(throwable);
            return;
        }
        KTicketConfigurationView kTicketConfigurationView2 = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView2 != null) {
            kTicketConfigurationView2.setTicketSalesContentData(this.ticketSalesContentData);
        }
        KConfigureTicketsInteractor kConfigureTicketsInteractor = this.configureTicketsInteractor;
        Object payload = event.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        List<SellableProduct> sellableProductsFromResponse = kConfigureTicketsInteractor.getSellableProductsFromResponse((KProductListingResponse) payload, this.couchbaseResourceManager);
        this.sellableProducts = sellableProductsFromResponse;
        SellableProduct sellableProduct = sellableProductsFromResponse.get(0);
        this.sellableProduct = sellableProduct;
        this.configureTicketsInteractor.setSellableProduct(sellableProduct);
        if (hasReservationRequiredFeature()) {
            setImportantInformation();
        }
        Object payload2 = event.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload2, "getPayload(...)");
        displayResponseInformation((KProductListingResponse) payload2);
        if (((KProductListingResponse) event.getPayload()).getIsContentMissing()) {
            Throwable throwable2 = event.getThrowable();
            Intrinsics.checkNotNullExpressionValue(throwable2, "getThrowable(...)");
            showError(throwable2);
        }
    }

    public final void onTicketTypeSelected(@NotNull TicketTypeItem ticketTypeItem) {
        Object next;
        Intrinsics.checkNotNullParameter(ticketTypeItem, "ticketTypeItem");
        Iterator<T> it = this.sellableProducts.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SellableProduct) next).getProductKey().getAddOn(), ticketTypeItem.getProductAddOn()));
        SellableProduct sellableProduct = (SellableProduct) next;
        this.sellableProduct = sellableProduct;
        this.configureTicketsInteractor.setSellableProduct(sellableProduct);
        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = this.analyticsManager;
        if (kConfigureTicketsAnalyticsManager != null) {
            int i = this.numberOfDaysSelected;
            CalendarDelegate calendarDelegate = this.calendarDelegate;
            Integer numValueOf = calendarDelegate != null ? Integer.valueOf(calendarDelegate.getCalendarWindow()) : null;
            CalendarDelegate calendarDelegate2 = this.calendarDelegate;
            kConfigureTicketsAnalyticsManager.trackTicketTypeClickAction(i, numValueOf, calendarDelegate2 != null ? calendarDelegate2.getStringCurrentCalendar() : null, analyticsTicketTypeLabelForSellableProduct(this.sellableProduct));
        }
        addViewsBelowTicketTypeSelection$default(this, null, 1, null);
        this.persistedParkFacilityId = null;
        this.persistedTicketTypeAddon = ticketTypeItem.getProductAddOn();
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if ((kTicketConfigurationView == null || !kTicketConfigurationView.isAccessibilityOn()) && !this.hasScrolledToPartyMix) {
            scrollToPartyMix();
            this.hasScrolledToPartyMix = true;
        }
    }

    public final void resetFlow() {
        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
        if (kTicketConfigurationView != null) {
            kTicketConfigurationView.removeAllViews();
        }
    }

    public final void retryFetchCalendarPrices() {
        CalendarDelegate calendarDelegate = this.calendarDelegate;
        Intrinsics.checkNotNull(calendarDelegate);
        onChangedMonth(calendarDelegate.getCurrentVisibleMonth());
    }

    public final void trackBlockoutDatesApplyLink(@Nullable String offerName) {
    }

    public final void trackBlockoutDatesLink(@Nullable String offerName) {
    }

    public final void trackOnLowestPricesSelectedLink() {
    }

    public final void trackViewCalendarAction(@Nullable String ctaText) {
        KConfigureTicketsAnalyticsManager kConfigureTicketsAnalyticsManager = this.analyticsManager;
        if (kConfigureTicketsAnalyticsManager != null) {
            kConfigureTicketsAnalyticsManager.trackViewCalendarAction(ctaText);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    private final ArrayList<PricePerGroup> getPricesPerGroup(SellableProduct sellableProduct) {
        ProductPricing dayInformationProductPricing;
        String currency;
        boolean zIsEnabled;
        boolean zIsAvailable;
        boolean zIsStopSale;
        BigDecimal subtotal;
        ArrayList<PricePerGroup> arrayList = new ArrayList<>();
        for (ProductInformation productInformation : sellableProduct.getProductInformationList()) {
            Object obj = null;
            if (this.configureTicketsInteractor.getIsVariablePricing(this.numberOfDaysSelected) && !hasSeasonalPassFeature()) {
                Intrinsics.checkNotNull(productInformation);
                CalendarPricing calendarPricing = getCalendarPricing(productInformation);
                dayInformationProductPricing = calendarPricing != null ? calendarPricing.getProductPricing() : null;
                zIsStopSale = calendarPricing != null ? calendarPricing.isStopSale() : false;
                zIsAvailable = calendarPricing != null ? calendarPricing.isAvailable() : false;
                zIsEnabled = calendarPricing != null ? calendarPricing.isEnabled() : false;
                if (dayInformationProductPricing != null) {
                    currency = PriceUtils.formatCurrency(dayInformationProductPricing.getSubtotal(), this.locale);
                } else {
                    CalendarDelegate calendarDelegate = this.calendarDelegate;
                    if (calendarDelegate == null) {
                        subtotal = null;
                    } else {
                        KTicketConfigurationView kTicketConfigurationView = (KTicketConfigurationView) this.view;
                        ProductPricing currentCalendarProductPricing = calendarDelegate.getCurrentCalendarProductPricing(kTicketConfigurationView != null ? kTicketConfigurationView.getCalendarItem() : null, AgeGroup.ADULT);
                        if (currentCalendarProductPricing != null) {
                            subtotal = currentCalendarProductPricing.getSubtotal();
                        } else {
                            subtotal = null;
                        }
                    }
                    currency = PriceUtils.formatCurrency(subtotal, this.locale);
                }
            } else {
                Intrinsics.checkNotNull(productInformation);
                dayInformationProductPricing = getDayInformationProductPricing(productInformation);
                currency = PriceUtils.formatCurrency(dayInformationProductPricing != null ? dayInformationProductPricing.getSubtotal() : null, this.locale);
                zIsEnabled = true;
                zIsAvailable = true;
                zIsStopSale = false;
            }
            List<DayInformation> dayInformationList = productInformation.getDayInformationList();
            Intrinsics.checkNotNullExpressionValue(dayInformationList, "getDayInformationList(...)");
            for (Object obj2 : dayInformationList) {
                if (((DayInformation) obj2).getDayNumber() == this.numberOfDaysSelected) {
                    obj = obj2;
                    break;
                }
            }
            boolean z = obj != null;
            BV bv = this.view;
            Intrinsics.checkNotNull(bv);
            AgeGroup ageGroup = productInformation.getAgeGroup();
            Intrinsics.checkNotNullExpressionValue(ageGroup, "getAgeGroup(...)");
            PricePerGroup.Builder ageGroup2 = new PricePerGroup.Builder().setFormattedPrice(currency).setStartAge(productInformation.getStartAge()).setAgeGroup(((KTicketConfigurationView) bv).getAgeGroupName(ageGroup));
            if (isValidStepPricing(productInformation, sellableProduct)) {
                ageGroup2.setPriceDifference(this.ticketCommerceResourceProvider.provideUpsellPricingDescription(PriceUtils.formatCurrency(productInformation.getUpsellPrice().getDifference(), this.locale)));
                ageGroup2.setPriceDifferenceDescription(productInformation.getUpsellPrice().getDifferenceDescription());
            }
            ageGroup2.setPrice(dayInformationProductPricing);
            ageGroup2.setIsStopSale(zIsStopSale);
            ageGroup2.setIsAvailable(zIsAvailable);
            ageGroup2.setIsEnabled(zIsEnabled);
            ageGroup2.setIsProductOffered(z);
            arrayList.add(ageGroup2.build());
        }
        return arrayList;
    }
}
