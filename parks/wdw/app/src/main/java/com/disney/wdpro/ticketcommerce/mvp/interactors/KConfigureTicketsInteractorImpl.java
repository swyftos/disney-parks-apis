package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.DayInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.ImportantDetailsData;
import com.disney.wdpro.ticketcommerce.mvp.models.KProductCard;
import com.disney.wdpro.ticketcommerce.mvp.models.KProductListingResponse;
import com.disney.wdpro.ticketcommerce.mvp.models.KThemeParkData;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductKey;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketSalesContentData;
import com.disney.wdpro.ticketcommerce.mvp.utils.KModelFactory;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.ParkHoursScheduleRepository;
import com.disney.wdpro.ticketcommerce.ui.model.ConfigureTicketSelection;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.SellableTicketsRequestData;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.KListOfSellableTicketsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.KProduct;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.KStartingFromPrice;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.KTicketDay;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.MobileDescription;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.Name;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.SectionContent;
import com.disney.wdpro.ticketsandpasses.service.model.script.HeroImageResponse;
import com.google.common.base.p;
import com.google.common.collect.q1;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import jm0.i;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000À\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u009e\u00012\u00020\u00012\u00020\u0002:\u0002\u009e\u0001B\u008b\u0001\b\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J%\u0010+\u001a\u00020*2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u001b\u00100\u001a\u0004\u0018\u00010/2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b0\u00101J\u001b\u00104\u001a\u0004\u0018\u00010!2\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105J%\u0010;\u001a\b\u0012\u0004\u0012\u00020:0%2\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0%2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010D\u001a\u00020C2\b\u0010B\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020:H\u0016¢\u0006\u0004\bF\u0010GJ#\u0010K\u001a\u00020!2\b\u0010I\u001a\u0004\u0018\u00010H2\b\u0010J\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\b\u0012\u0004\u0012\u00020*0%H\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020HH\u0016¢\u0006\u0004\bO\u0010PJ\u001f\u0010T\u001a\u00020Q2\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020QH\u0016¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\b\u0012\u0004\u0012\u00020V0%H\u0016¢\u0006\u0004\bW\u0010NJ\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020!0%2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bX\u0010YJ\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0%2\u0006\u0010[\u001a\u00020ZH\u0016¢\u0006\u0004\b]\u0010^J\u000f\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\b`\u0010aJ'\u0010f\u001a\u00020e2\u0006\u0010b\u001a\u00020!2\u0006\u0010c\u001a\u00020!2\u0006\u0010d\u001a\u00020!H\u0016¢\u0006\u0004\bf\u0010gJ-\u0010j\u001a\b\u0012\u0004\u0012\u00020i0h2\u0006\u0010I\u001a\u00020H2\u0006\u0010B\u001a\u00020:2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bj\u0010kJ;\u0010m\u001a\b\u0012\u0004\u0012\u00020i0%2\f\u0010l\u001a\b\u0012\u0004\u0012\u00020i0%2\u0006\u0010I\u001a\u00020H2\u0006\u0010B\u001a\u00020:2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bm\u0010nJ!\u0010o\u001a\u0004\u0018\u00010!2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u00109\u001a\u000208¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020_2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bq\u0010rJ\u0017\u0010u\u001a\u00020C2\u0006\u0010t\u001a\u00020sH\u0016¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020sH\u0016¢\u0006\u0004\bw\u0010xJ\u000f\u0010z\u001a\u00020yH\u0016¢\u0006\u0004\bz\u0010{J\u001b\u0010~\u001a\u0004\u0018\u00010}2\b\u0010|\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b~\u0010\u007fJ(\u0010\u0082\u0001\u001a\u00030\u0081\u00012\b\u0010\"\u001a\u0004\u0018\u00010!2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0013\u0010\u0085\u0001\u001a\u00030\u0084\u0001H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0014\u0010\u0087\u0001\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\"\u0010\u008b\u0001\u001a\u0012\u0012\u0004\u0012\u00020!\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u0089\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0014\u0010\u008d\u0001\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u0088\u0001J\u0014\u0010\u008e\u0001\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u0088\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u008f\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u0090\u0001R\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u0091\u0001R\u0015\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010\u0092\u0001R\u0015\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010\u0093\u0001R\u0017\u0010\u0094\u0001\u001a\u00020!8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0019\u0010B\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bB\u0010\u0096\u0001R\u0019\u0010t\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bt\u0010\u0097\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0019\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b3\u0010\u009a\u0001R\u001a\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\"\u0010\u0095\u0001¨\u0006\u009f\u0001"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractorImpl;", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/CheckoutBodyInteractorImpl;", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor;", "Lcom/disney/wdpro/ticketsandpasses/service/api/lexvas/LexvasApiClient;", "lexvasApiClient", "Lcom/disney/wdpro/ticketsandpasses/service/api/scriptlet/TicketSalesScriptletApiClient;", "ticketSalesScriptletApiClient", "Lcom/disney/wdpro/ticketcommerce/TicketCommerceConfiguration;", "ticketCommerceConfiguration", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/ImportantDetailsInteractor;", "importantDetailsInteractor", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/DescriptionInteractor;", "descriptionInteractor", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "commerceHybridConfiguration", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/ticketcommerce/mvp/utils/KModelFactory;", "kModelFactory", "Lcom/disney/wdpro/ticketcommerce/ui/managers/ParkHoursScheduleRepository;", "parkHoursScheduleRepository", "<init>", "(Lcom/disney/wdpro/ticketsandpasses/service/api/lexvas/LexvasApiClient;Lcom/disney/wdpro/ticketsandpasses/service/api/scriptlet/TicketSalesScriptletApiClient;Lcom/disney/wdpro/ticketcommerce/TicketCommerceConfiguration;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/ticketcommerce/mvp/interactors/ImportantDetailsInteractor;Lcom/disney/wdpro/ticketcommerce/mvp/interactors/DescriptionInteractor;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/ticketcommerce/mvp/utils/KModelFactory;Lcom/disney/wdpro/ticketcommerce/ui/managers/ParkHoursScheduleRepository;)V", "", TicketsAndPassesConstants.KEY_AFFILIATION, "getDiscountGroupFromAffiliation", "(Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KProduct;", "kProductList", "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;", TicketCommerceConstants.AGE_GROUP_OPTION_TYPE, "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductInformation;", "getProductInformation", "(Ljava/util/List;Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;)Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductInformation;", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Pricing;", "pricing", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductPricing;", "buildProductPricing", "(Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Pricing;)Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductPricing;", "Lcom/disney/wdpro/ticketsandpasses/service/model/script/HeroImageResponse;", "heroImageResponse", "getHeroImage", "(Lcom/disney/wdpro/ticketsandpasses/service/model/script/HeroImageResponse;)Ljava/lang/String;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse;", "ticketSalesResponse", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "couchbaseResourceManager", "Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;", "getSellableProductsFromResponse", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse;Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;)Ljava/util/List;", "Ljava/util/Calendar;", "currentCalendar", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "getParksFromResponse", "(Ljava/util/Calendar;)Ljava/util/List;", "sellableProduct", "", "setSellableProduct", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;)V", "getSellableProduct", "()Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;", "", "numberOfDays", "facilityId", "getProductInstanceId", "(Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "getSellableProductInformationList", "()Ljava/util/List;", "getPartyMixerMaxValue", "()I", "Ljava/math/BigDecimal;", "price", "value", "getItemsPrice", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;)Ljava/math/BigDecimal;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/DayInformation;", "getDayInformationList", "getLowestPriceMonths", "(I)Ljava/util/List;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ImportantDetailsData;", "importantDetailsData", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ImportantDetails;", "getImportantDetails", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/ImportantDetailsData;)Ljava/util/List;", "", "isResidentOffersEnabled", "()Z", "ticketDescription", "linkTitle", "linkDescription", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;", "buildTicketTypeDescription", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;", "createNonVariablePricedPartyMix", "(ILcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;)Ljava/util/ArrayList;", "partyMixItems", "updateNonVariablePricedPartyMix", "(Ljava/util/List;ILcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;)Ljava/util/List;", "provideAgeGroupText", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;)Ljava/lang/String;", "getIsVariablePricing", "(I)Z", "Lcom/disney/wdpro/ticketcommerce/ui/model/ConfigureTicketSelection;", "configureTicketSelection", "setConfigureTicketSelection", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ConfigureTicketSelection;)V", "getConfigureTicketSelection", "()Lcom/disney/wdpro/ticketcommerce/ui/model/ConfigureTicketSelection;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder;", "createTicketOrderForUnifiedCheckout", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder;", "resolution", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor$KTicketSalesHeroImageEvent;", "fetchHeroImage", "(Ljava/lang/String;)Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor$KTicketSalesHeroImageEvent;", "productTypeId", "Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor$KTicketSalesResponseEvent;", "fetchData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractor$KTicketSalesResponseEvent;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/TicketSalesContentData;", "getTicketSalesContentData", "()Lcom/disney/wdpro/ticketcommerce/mvp/models/TicketSalesContentData;", "get1DayParkDescription", "()Ljava/lang/String;", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/SectionContent;", "getMobileContent", "()Ljava/util/Map;", "getCanUseStartDate", "getCanUseEndDate", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/ticketcommerce/mvp/utils/KModelFactory;", "Lcom/disney/wdpro/ticketcommerce/ui/managers/ParkHoursScheduleRepository;", "LEARN_MORE_KEY", "Ljava/lang/String;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;", "Lcom/disney/wdpro/ticketcommerce/ui/model/ConfigureTicketSelection;", "kProductListingResponse", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse;", "Lcom/disney/wdpro/ticketsandpasses/service/model/script/HeroImageResponse;", "Lcom/disney/wdpro/ticketsandpasses/service/DisneyThemePark;", "disneyThemePark", "Lcom/disney/wdpro/ticketsandpasses/service/DisneyThemePark;", "Companion", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKConfigureTicketsInteractorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KConfigureTicketsInteractorImpl.kt\ncom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractorImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,523:1\n216#2,2:524\n1869#3,2:526\n1869#3:528\n774#3:529\n865#3,2:530\n1870#3:532\n1869#3,2:533\n1#4:535\n*S KotlinDebug\n*F\n+ 1 KConfigureTicketsInteractorImpl.kt\ncom/disney/wdpro/ticketcommerce/mvp/interactors/KConfigureTicketsInteractorImpl\n*L\n97#1:524,2\n139#1:526,2\n193#1:528\n196#1:529\n196#1:530,2\n193#1:532\n272#1:533,2\n*E\n"})
public final class KConfigureTicketsInteractorImpl extends CheckoutBodyInteractorImpl implements KConfigureTicketsInteractor {
    private static final int PARTY_MIXER_MAX_VALUE = 20;
    private static final int ZERO_POSITION = 0;

    @NotNull
    private final String LEARN_MORE_KEY;

    @Nullable
    private String affiliation;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @Nullable
    private ConfigureTicketSelection configureTicketSelection;

    @Nullable
    private final DisneyThemePark disneyThemePark;

    @Nullable
    private HeroImageResponse heroImageResponse;

    @NotNull
    private final KModelFactory kModelFactory;

    @Nullable
    private KProductListingResponse kProductListingResponse;

    @NotNull
    private final ParkHoursScheduleRepository parkHoursScheduleRepository;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @Nullable
    private SellableProduct sellableProduct;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AgeGroup.values().length];
            try {
                iArr[AgeGroup.CHILD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public KConfigureTicketsInteractorImpl(@Nullable LexvasApiClient lexvasApiClient, @Nullable TicketSalesScriptletApiClient ticketSalesScriptletApiClient, @Nullable TicketCommerceConfiguration ticketCommerceConfiguration, @Nullable AuthenticationManager authenticationManager, @Nullable ImportantDetailsInteractor importantDetailsInteractor, @Nullable DescriptionInteractor descriptionInteractor, @Nullable x xVar, @Nullable o oVar, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @Nullable CommerceHybridConfiguration commerceHybridConfiguration, @NotNull ProfileManager profileManager, @NotNull KModelFactory kModelFactory, @NotNull ParkHoursScheduleRepository parkHoursScheduleRepository) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, lexvasApiClient, ticketSalesScriptletApiClient, importantDetailsInteractor, descriptionInteractor, oVar, remoteConfiguration, commerceHybridConfiguration);
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(kModelFactory, "kModelFactory");
        Intrinsics.checkNotNullParameter(parkHoursScheduleRepository, "parkHoursScheduleRepository");
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.profileManager = profileManager;
        this.kModelFactory = kModelFactory;
        this.parkHoursScheduleRepository = parkHoursScheduleRepository;
        this.LEARN_MORE_KEY = "<Learn More>";
        this.disneyThemePark = ticketCommerceConfiguration != null ? ticketCommerceConfiguration.getThemePark() : null;
    }

    private final ProductPricing buildProductPricing(Pricing pricing) {
        p partySelectMap;
        ProductPricing.Builder builder = new ProductPricing.Builder();
        builder.setCurrency(pricing != null ? pricing.getCurrency() : null);
        builder.setSubtotal(new BigDecimal(pricing != null ? pricing.getSubtotal() : null));
        builder.setTax(new BigDecimal(pricing != null ? pricing.getTax() : null));
        builder.setTotal(new BigDecimal(pricing != null ? pricing.getTotal() : null));
        if (pricing != null && (partySelectMap = pricing.getPartySelectMap()) != null && partySelectMap.d()) {
            p partySelectMap2 = pricing != null ? pricing.getPartySelectMap() : null;
            Intrinsics.checkNotNull(partySelectMap2);
            builder.setPartySelectMap((Map) partySelectMap2.c());
        }
        return builder.build();
    }

    private final String getDiscountGroupFromAffiliation(String affiliation) {
        if (affiliation == null) {
            return null;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = affiliation.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase != null) {
            return StringsKt.replace$default(lowerCase, "_", "-", false, 4, (Object) null);
        }
        return null;
    }

    private final String getHeroImage(HeroImageResponse heroImageResponse) {
        p mdpi = heroImageResponse != null ? heroImageResponse.getMdpi() : null;
        Intrinsics.checkNotNull(mdpi);
        if (mdpi.d()) {
            return (String) heroImageResponse.getMdpi().c();
        }
        if (heroImageResponse.getHdpi().d()) {
            return (String) heroImageResponse.getHdpi().c();
        }
        if (heroImageResponse.getXhdpi().d()) {
            return (String) heroImageResponse.getXhdpi().c();
        }
        if (heroImageResponse.getXxhdpi().d()) {
            return (String) heroImageResponse.getXxhdpi().c();
        }
        return heroImageResponse.getXxxhdpi().d() ? (String) heroImageResponse.getXxxhdpi().c() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable getParksFromResponse$lambda$0$0$1(Schedule schedule) {
        return Long.valueOf(schedule.getStartDate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable getParksFromResponse$lambda$0$0$2(Schedule schedule) {
        return Long.valueOf(schedule.getStartDate());
    }

    private final ProductInformation getProductInformation(List<KProduct> kProductList, AgeGroup ageGroup) {
        KTicketDay kTicketDay;
        KStartingFromPrice startingFromPrice;
        String[] priceDates;
        KStartingFromPrice startingFromPrice2;
        String pricePerDay;
        ArrayList<KTicketDay> ticketDays;
        Object next;
        Integer numDays;
        String numDays2;
        Name name;
        Name name2;
        ProductInformation.Builder builder = new ProductInformation.Builder();
        ArrayList arrayList = new ArrayList();
        builder.setAgeGroup(ageGroup);
        for (KProduct kProduct : kProductList) {
            DayInformation.Builder builder2 = new DayInformation.Builder();
            Map names = kProduct.getNames();
            List<String> list = null;
            String text = (names == null || (name2 = (Name) names.get(TicketCommerceConstants.NAME_KEY_WDPRO_MOBILE_NAME)) == null) ? null : name2.getText();
            Map names2 = kProduct.getNames();
            String text2 = (names2 == null || (name = (Name) names2.get(TicketCommerceConstants.NAME_KEY_STANDARD_NAME)) == null) ? null : name.getText();
            builder2.setProductInstanceId(kProduct.getId());
            builder2.setSku(kProduct.getSku());
            if (text != null) {
                builder2.setProductName(text);
            } else if (text2 != null) {
                builder2.setProductName(text2);
            }
            String[] policyIds = kProduct.getPolicyIds();
            builder2.setPolicyIds(policyIds != null ? ArraysKt.toList(policyIds) : null);
            String[] featureIds = kProduct.getFeatureIds();
            builder2.setFeatureIds(featureIds != null ? ArraysKt.toList(featureIds) : null);
            if (kProduct.getPricing() != null) {
                builder2.setNonVariableProductPricing(buildProductPricing(kProduct.getPricing()));
            }
            String numDays3 = kProduct.getNumDays();
            if (numDays3 != null) {
                builder2.setDayNumber(Integer.parseInt(numDays3));
            }
            KProductListingResponse kProductListingResponse = this.kProductListingResponse;
            if (kProductListingResponse == null || (ticketDays = kProductListingResponse.getTicketDays()) == null) {
                kTicketDay = null;
            } else {
                Iterator<T> it = ticketDays.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    numDays = ((KTicketDay) next).getNumDays();
                    numDays2 = kProduct.getNumDays();
                } while (!Intrinsics.areEqual(numDays, numDays2 != null ? Integer.valueOf(Integer.parseInt(numDays2)) : null));
                kTicketDay = (KTicketDay) next;
            }
            ProductPricing.Builder builder3 = new ProductPricing.Builder();
            if (kTicketDay != null && (startingFromPrice2 = kTicketDay.getStartingFromPrice()) != null && (pricePerDay = startingFromPrice2.getPricePerDay()) != null) {
                builder3.setPricePerDay(new BigDecimal(pricePerDay));
            }
            builder2.setIsVariablePricing(kTicketDay != null ? Intrinsics.areEqual(kTicketDay.isVariablePricing(), Boolean.TRUE) : false);
            if (kTicketDay != null && (startingFromPrice = kTicketDay.getStartingFromPrice()) != null && (priceDates = startingFromPrice.getPriceDates()) != null) {
                list = ArraysKt.toList(priceDates);
            }
            builder2.setLowestPriceMonths(list);
            builder2.setProductPricing(builder3.build());
            DayInformation dayInformationBuild = builder2.build();
            Intrinsics.checkNotNullExpressionValue(dayInformationBuild, "build(...)");
            arrayList.add(dayInformationBuild);
        }
        builder.setDayInformationList(arrayList);
        ProductInformation productInformationBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(productInformationBuild, "build(...)");
        return productInformationBuild;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public GeneralDynamicDescription buildTicketTypeDescription(@NotNull String ticketDescription, @NotNull String linkTitle, @NotNull String linkDescription) {
        Intrinsics.checkNotNullParameter(ticketDescription, "ticketDescription");
        Intrinsics.checkNotNullParameter(linkTitle, "linkTitle");
        Intrinsics.checkNotNullParameter(linkDescription, "linkDescription");
        GeneralDynamicDescription generalDynamicDescription = new GeneralDynamicDescription();
        int length = ticketDescription.length();
        generalDynamicDescription.setDescription(ticketDescription + " " + linkTitle);
        generalDynamicDescription.setStartLinkPosition(length + 1);
        generalDynamicDescription.setEndLinkPosition(length + linkTitle.length() + 1);
        generalDynamicDescription.setLinkTitle(linkTitle);
        return generalDynamicDescription;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public ArrayList<PartyMixItem> createNonVariablePricedPartyMix(int numberOfDays, @NotNull SellableProduct sellableProduct, @NotNull CouchbaseResourceManager couchbaseResourceManager) {
        Intrinsics.checkNotNullParameter(sellableProduct, "sellableProduct");
        Intrinsics.checkNotNullParameter(couchbaseResourceManager, "couchbaseResourceManager");
        ArrayList<PartyMixItem> arrayList = new ArrayList<>();
        for (ProductInformation productInformation : sellableProduct.getProductInformationList()) {
            for (DayInformation dayInformation : productInformation.getDayInformationList()) {
                if (dayInformation.getDayNumber() == numberOfDays) {
                    PartyMixItem partyMixItem = new PartyMixItem(productInformation.getAgeGroup(), provideAgeGroupText(productInformation.getAgeGroup(), couchbaseResourceManager), dayInformation.getNonVariableProductPricing().getSubtotal(), dayInformation.getNonVariableProductPricing(), productInformation.getAgeGroup().getStartAge());
                    partyMixItem.setProductInstanceId(dayInformation.getProductInstanceId());
                    partyMixItem.setSku(dayInformation.getSku());
                    arrayList.add(partyMixItem);
                }
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public TicketOrder createTicketOrderForUnifiedCheckout() {
        TicketOrder ticketOrderBuildUnifiedCheckoutBody = buildUnifiedCheckoutBody(this.configureTicketSelection);
        Intrinsics.checkNotNullExpressionValue(ticketOrderBuildUnifiedCheckoutBody, "buildUnifiedCheckoutBody(...)");
        return ticketOrderBuildUnifiedCheckoutBody;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public KConfigureTicketsInteractor.KTicketSalesResponseEvent fetchData(@Nullable String affiliation, @Nullable String productTypeId) {
        KConfigureTicketsInteractor.KTicketSalesResponseEvent kTicketSalesResponseEvent = new KConfigureTicketsInteractor.KTicketSalesResponseEvent();
        this.affiliation = affiliation;
        try {
            this.profile = this.profileManager.getAggregatedProfile();
        } catch (Exception e) {
            e.getMessage();
        }
        try {
            DisneyThemePark themePark = this.ticketCommerceConfiguration.getThemePark();
            KListOfSellableTicketsResponse kListOfSellableTicketsResponse = this.ticketSalesScriptletApiClient.getKListOfSellableTicketsResponse(SellableTicketsRequestData.builder().affiliations(affiliation).productTypeId(productTypeId).storeId(themePark.getDisneyMobileStoreId()).themePark(themePark.getDisneyStoreId()).discountGroup(getDiscountGroupFromAffiliation(affiliation)).sellableDate(this.ticketCommerceConfiguration.getTicketSalesSellableDate()).build());
            Intrinsics.checkNotNullExpressionValue(kListOfSellableTicketsResponse, "getKListOfSellableTicketsResponse(...)");
            KProductListingResponse kProductListingResponseBuildProductListingResponse = this.kModelFactory.buildProductListingResponse(kListOfSellableTicketsResponse, affiliation);
            this.kProductListingResponse = kProductListingResponseBuildProductListingResponse;
            kTicketSalesResponseEvent.setResult(kProductListingResponseBuildProductListingResponse);
            KProductListingResponse kProductListingResponse = this.kProductListingResponse;
            Intrinsics.checkNotNull(kProductListingResponse);
            if (kProductListingResponse.getIsContentMissing()) {
                this.crashHelper.logHandledException(new Exception("Error, Product Listing service content missing"));
            }
        } catch (Exception e2) {
            this.crashHelper.logHandledException(e2);
            kTicketSalesResponseEvent.setException(e2);
        }
        return kTicketSalesResponseEvent;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @Nullable
    public KConfigureTicketsInteractor.KTicketSalesHeroImageEvent fetchHeroImage(@Nullable String resolution) {
        KConfigureTicketsInteractor.KTicketSalesHeroImageEvent kTicketSalesHeroImageEvent = new KConfigureTicketsInteractor.KTicketSalesHeroImageEvent();
        HeroImageResponse heroImageResponse = this.heroImageResponse;
        if (heroImageResponse != null) {
            kTicketSalesHeroImageEvent.setResult(getHeroImage(heroImageResponse));
            return kTicketSalesHeroImageEvent;
        }
        try {
            TicketSalesScriptletApiClient ticketSalesScriptletApiClient = this.ticketSalesScriptletApiClient;
            DisneyThemePark disneyThemePark = this.disneyThemePark;
            HeroImageResponse ticketSalesHeroImage = ticketSalesScriptletApiClient.getTicketSalesHeroImage(resolution, disneyThemePark != null ? disneyThemePark.getDisneyStoreId() : null);
            this.heroImageResponse = ticketSalesHeroImage;
            kTicketSalesHeroImageEvent.setResult(getHeroImage(ticketSalesHeroImage));
            return kTicketSalesHeroImageEvent;
        } catch (IOException e) {
            kTicketSalesHeroImageEvent.setException(e);
            this.crashHelper.logHandledException(e);
            return kTicketSalesHeroImageEvent;
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @Nullable
    public String get1DayParkDescription() {
        Map<String, KProductCard> ticketCards;
        KProductCard kProductCard;
        KProductListingResponse kProductListingResponse = this.kProductListingResponse;
        if (kProductListingResponse == null || (ticketCards = kProductListingResponse.getTicketCards()) == null || (kProductCard = ticketCards.get(TicketCommerceConstants.TICKET_KEY)) == null) {
            return null;
        }
        return kProductCard.getProductCard1ParkPerDayDescription();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @Nullable
    public String getCanUseEndDate() {
        KProductListingResponse kProductListingResponse = this.kProductListingResponse;
        return CalendarUtils.trimTime(kProductListingResponse != null ? kProductListingResponse.getCanUseEndDateTime() : null);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @Nullable
    public String getCanUseStartDate() {
        KProductListingResponse kProductListingResponse = this.kProductListingResponse;
        return CalendarUtils.trimTime(kProductListingResponse != null ? kProductListingResponse.getCanUseStartDateTime() : null);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public ConfigureTicketSelection getConfigureTicketSelection() {
        ConfigureTicketSelection configureTicketSelection = this.configureTicketSelection;
        Intrinsics.checkNotNull(configureTicketSelection);
        return configureTicketSelection;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public List<DayInformation> getDayInformationList() {
        ArrayList<KTicketDay> ticketDays;
        String pricePerDay;
        ArrayList arrayList = new ArrayList();
        KProductListingResponse kProductListingResponse = this.kProductListingResponse;
        if (kProductListingResponse != null && (ticketDays = kProductListingResponse.getTicketDays()) != null) {
            for (KTicketDay kTicketDay : ticketDays) {
                DayInformation.Builder builder = new DayInformation.Builder();
                Integer numDays = kTicketDay.getNumDays();
                if (numDays != null) {
                    builder.setDayNumber(numDays.intValue());
                }
                ProductPricing.Builder builder2 = new ProductPricing.Builder();
                KStartingFromPrice startingFromPrice = kTicketDay.getStartingFromPrice();
                builder2.setPricePerDay((startingFromPrice == null || (pricePerDay = startingFromPrice.getPricePerDay()) == null) ? null : new BigDecimal(pricePerDay));
                Boolean boolIsVariablePricing = kTicketDay.isVariablePricing();
                if (boolIsVariablePricing != null) {
                    builder.setIsVariablePricing(boolIsVariablePricing.booleanValue());
                }
                builder.setProductPricing(builder2.build());
                DayInformation dayInformationBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(dayInformationBuild, "build(...)");
                arrayList.add(dayInformationBuild);
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public List<ImportantDetails> getImportantDetails(@NotNull ImportantDetailsData importantDetailsData) {
        Intrinsics.checkNotNullParameter(importantDetailsData, "importantDetailsData");
        List<String> listI = q1.i();
        SellableProduct sellableProduct = this.sellableProduct;
        Intrinsics.checkNotNull(sellableProduct);
        for (DayInformation dayInformation : sellableProduct.getProductInformationList().get(0).getDayInformationList()) {
            if (dayInformation.getDayNumber() == importantDetailsData.getNumberOfDays()) {
                listI = dayInformation.getPolicyIds();
                break;
            }
        }
        List<ImportantDetails> importantDetails = this.importantDetailsInteractor.getImportantDetails(listI, importantDetailsData);
        Intrinsics.checkNotNullExpressionValue(importantDetails, "getImportantDetails(...)");
        return importantDetails;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    public boolean getIsVariablePricing(int numberOfDays) {
        SellableProduct sellableProduct = this.sellableProduct;
        Intrinsics.checkNotNull(sellableProduct);
        for (DayInformation dayInformation : sellableProduct.getProductInformationList().get(0).getDayInformationList()) {
            if (dayInformation.getDayNumber() == numberOfDays) {
                return dayInformation.isVariablePricing();
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public BigDecimal getItemsPrice(@NotNull BigDecimal price, @NotNull BigDecimal value) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(value, "value");
        BigDecimal bigDecimalMultiply = price.multiply(value);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
        return bigDecimalMultiply;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public List<String> getLowestPriceMonths(int numberOfDays) {
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        SellableProduct sellableProduct = this.sellableProduct;
        Intrinsics.checkNotNull(sellableProduct);
        for (DayInformation dayInformation : sellableProduct.getProductInformationList().get(0).getDayInformationList()) {
            if (dayInformation.getDayNumber() == numberOfDays) {
                List<String> lowestPriceMonths = dayInformation.getLowestPriceMonths();
                Intrinsics.checkNotNullExpressionValue(lowestPriceMonths, "getLowestPriceMonths(...)");
                return lowestPriceMonths;
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @Nullable
    public Map<String, SectionContent> getMobileContent() {
        KProductListingResponse kProductListingResponse = this.kProductListingResponse;
        if (kProductListingResponse != null) {
            return kProductListingResponse.getMobileContent();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public List<ParkItem> getParksFromResponse(@Nullable Calendar currentCalendar) {
        List<KThemeParkData> themeParkData;
        Schedule schedule;
        Schedule schedule2;
        List listSplit$default;
        ArrayList arrayList = new ArrayList();
        KProductListingResponse kProductListingResponse = this.kProductListingResponse;
        if (kProductListingResponse != null && (themeParkData = kProductListingResponse.getThemeParkData()) != null) {
            for (KThemeParkData kThemeParkData : themeParkData) {
                List listSortedWith = null;
                if (currentCalendar != null) {
                    List<Schedule> listFindParkHours = this.parkHoursScheduleRepository.findParkHours(currentCalendar.getTime());
                    Intrinsics.checkNotNullExpressionValue(listFindParkHours, "findParkHours(...)");
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listFindParkHours) {
                        Schedule schedule3 = (Schedule) obj;
                        if (schedule3.getType() == Schedule.ScheduleType.OPERATING) {
                            String facilityId = schedule3.getFacilityId();
                            if (Intrinsics.areEqual((facilityId == null || (listSplit$default = StringsKt.split$default(facilityId, new String[]{TicketCommerceConstants.PRODUCT_STRING_JOINER_SEMI_COLON}, false, 0, 6, (Object) null)) == null) ? null : (String) listSplit$default.get(0), kThemeParkData.getFacilityId())) {
                                arrayList2.add(obj);
                            }
                        }
                    }
                    listSortedWith = CollectionsKt.sortedWith(arrayList2, ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.disney.wdpro.ticketcommerce.mvp.interactors.d
                        public final Object invoke(Object obj2) {
                            return KConfigureTicketsInteractorImpl.getParksFromResponse$lambda$0$0$1((Schedule) obj2);
                        }
                    }, new Function1() { // from class: com.disney.wdpro.ticketcommerce.mvp.interactors.e
                        public final Object invoke(Object obj2) {
                            return KConfigureTicketsInteractorImpl.getParksFromResponse$lambda$0$0$2((Schedule) obj2);
                        }
                    }}));
                }
                long endDate = 0;
                long startDate = (listSortedWith == null || !(listSortedWith.isEmpty() ^ true) || listSortedWith == null || (schedule2 = (Schedule) listSortedWith.get(0)) == null) ? 0L : schedule2.getStartDate();
                if (listSortedWith != null && (!listSortedWith.isEmpty()) && listSortedWith != null && (schedule = (Schedule) listSortedWith.get(0)) != null) {
                    endDate = schedule.getEndDate();
                }
                long j = endDate;
                String name = kThemeParkData.getName();
                String imageURL = kThemeParkData.getImageURL();
                String facilityId2 = kThemeParkData.getFacilityId();
                String startingFromPrice = kThemeParkData.getStartingFromPrice();
                String sortOrder = kThemeParkData.getSortOrder();
                arrayList.add(new ParkItem(RecyclerViewConstants.PARK_ITEM, name, imageURL, facilityId2, startingFromPrice, startDate, j, sortOrder != null ? Integer.parseInt(sortOrder) : -1, this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForTicketsParkHours"), false)));
            }
        }
        CollectionsKt.sort(arrayList);
        return arrayList;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    public int getPartyMixerMaxValue() {
        return 20;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public String getProductInstanceId(@Nullable Integer numberOfDays, @Nullable String facilityId) {
        SellableProduct sellableProduct = this.sellableProduct;
        Intrinsics.checkNotNull(sellableProduct);
        for (ProductInformation productInformation : sellableProduct.getProductInformationList()) {
            if (Intrinsics.areEqual(productInformation.getAgeGroup().name(), TicketCommerceConstants.ADULT)) {
                for (DayInformation dayInformation : productInformation.getDayInformationList()) {
                    int dayNumber = dayInformation.getDayNumber();
                    if (numberOfDays != null && dayNumber == numberOfDays.intValue()) {
                        if (numberOfDays.intValue() != 1 || facilityId == null) {
                            String productInstanceId = dayInformation.getProductInstanceId();
                            Intrinsics.checkNotNullExpressionValue(productInstanceId, "getProductInstanceId(...)");
                            return productInstanceId;
                        }
                        List<String> featureIds = dayInformation.getFeatureIds();
                        if (featureIds != null && featureIds.contains(facilityId)) {
                            String productInstanceId2 = dayInformation.getProductInstanceId();
                            Intrinsics.checkNotNullExpressionValue(productInstanceId2, "getProductInstanceId(...)");
                            return productInstanceId2;
                        }
                    }
                }
            }
        }
        return "";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public SellableProduct getSellableProduct() {
        i.b(this.sellableProduct);
        SellableProduct sellableProduct = this.sellableProduct;
        Intrinsics.checkNotNull(sellableProduct);
        return sellableProduct;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public List<ProductInformation> getSellableProductInformationList() {
        SellableProduct sellableProduct = this.sellableProduct;
        Intrinsics.checkNotNull(sellableProduct);
        List<ProductInformation> productInformationList = sellableProduct.getProductInformationList();
        Intrinsics.checkNotNullExpressionValue(productInformationList, "getProductInformationList(...)");
        return productInformationList;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public List<SellableProduct> getSellableProductsFromResponse(@NotNull KProductListingResponse ticketSalesResponse, @NotNull CouchbaseResourceManager couchbaseResourceManager) {
        String productCardDescription;
        Intrinsics.checkNotNullParameter(ticketSalesResponse, "ticketSalesResponse");
        Intrinsics.checkNotNullParameter(couchbaseResourceManager, "couchbaseResourceManager");
        ArrayList arrayList = new ArrayList();
        this.kProductListingResponse = ticketSalesResponse;
        Map<String, KProductCard> ticketCards = ticketSalesResponse.getTicketCards();
        if (ticketCards != null) {
            for (Map.Entry<String, KProductCard> entry : ticketCards.entrySet()) {
                SellableProduct.Builder builder = new SellableProduct.Builder();
                ArrayList arrayList2 = new ArrayList();
                ProductKey.Builder builder2 = new ProductKey.Builder();
                builder.setProductTypeId(((KProduct) CollectionsKt.toList(entry.getValue().getAdultProductList()).get(0)).getUrlFriendlyId());
                builder.setProductTypeName(entry.getValue().getProductCardTitle());
                Map<String, Map<String, List<MobileDescription>>> mobileDescriptions = ticketSalesResponse.getMobileDescriptions();
                Map<String, List<MobileDescription>> map = mobileDescriptions != null ? mobileDescriptions.get(entry.getKey()) : null;
                if (map != null && (productCardDescription = entry.getValue().getProductCardDescription()) != null && StringsKt.contains$default(productCardDescription, this.LEARN_MORE_KEY, false, 2, (Object) null)) {
                    builder.setGeneralDynamicDescription(this.descriptionInteractor.buildLearnMoreDescription(map.get(this.affiliation), this.LEARN_MORE_KEY, couchbaseResourceManager.getSelectTicketTypeString(CouchbaseResourceConstants.LEARN_MORE), entry.getValue().getProductCardDescription()));
                }
                builder.setProductListDescription(entry.getValue().getProductCardDescription());
                builder.setImageUrl(entry.getValue().getImageUrl());
                builder.setAffiliationKey(this.affiliation);
                builder2.setAddOn(entry.getKey());
                builder2.setDiscountGroup(getDiscountGroupFromAffiliation(ticketSalesResponse.getAffiliation()));
                builder2.setProductType(((KProduct) CollectionsKt.toList(entry.getValue().getAdultProductList()).get(0)).getUrlFriendlyId());
                ProductInformation productInformation = getProductInformation(entry.getValue().getAdultProductList(), AgeGroup.ADULT);
                ProductInformation productInformation2 = getProductInformation(entry.getValue().getChildProductList(), AgeGroup.CHILD);
                arrayList2.add(productInformation);
                arrayList2.add(productInformation2);
                builder.setProductKey(builder2.build());
                builder.setProductInformationList(arrayList2);
                SellableProduct sellableProductBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(sellableProductBuild, "build(...)");
                arrayList.add(sellableProductBuild);
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public TicketSalesContentData getTicketSalesContentData() {
        TicketSalesContentData ticketSalesContentData = new TicketSalesContentData();
        KProductListingResponse kProductListingResponse = this.kProductListingResponse;
        ticketSalesContentData.setMobilePolicyMap(kProductListingResponse != null ? kProductListingResponse.getMobilePolicyMap() : null);
        ticketSalesContentData.setMobileDescriptions(MapsKt.emptyMap());
        return ticketSalesContentData;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    public boolean isResidentOffersEnabled() {
        return this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForAllGuestResidentOffersAndroid"), false);
    }

    @Nullable
    public final String provideAgeGroupText(@Nullable AgeGroup ageGroup, @NotNull CouchbaseResourceManager couchbaseResourceManager) {
        Intrinsics.checkNotNullParameter(couchbaseResourceManager, "couchbaseResourceManager");
        return (ageGroup == null ? -1 : WhenMappings.$EnumSwitchMapping$0[ageGroup.ordinal()]) == 1 ? couchbaseResourceManager.getSelectPartyString(CouchbaseResourceConstants.CHILD_AGE) : couchbaseResourceManager.getSelectPartyString(CouchbaseResourceConstants.ADULT_AGE);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    public void setConfigureTicketSelection(@NotNull ConfigureTicketSelection configureTicketSelection) {
        Intrinsics.checkNotNullParameter(configureTicketSelection, "configureTicketSelection");
        this.configureTicketSelection = configureTicketSelection;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    public void setSellableProduct(@Nullable SellableProduct sellableProduct) {
        i.b(sellableProduct);
        this.sellableProduct = sellableProduct;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor
    @NotNull
    public List<PartyMixItem> updateNonVariablePricedPartyMix(@NotNull List<? extends PartyMixItem> partyMixItems, int numberOfDays, @NotNull SellableProduct sellableProduct, @NotNull CouchbaseResourceManager couchbaseResourceManager) {
        Object next;
        Intrinsics.checkNotNullParameter(partyMixItems, "partyMixItems");
        Intrinsics.checkNotNullParameter(sellableProduct, "sellableProduct");
        Intrinsics.checkNotNullParameter(couchbaseResourceManager, "couchbaseResourceManager");
        for (ProductInformation productInformation : sellableProduct.getProductInformationList()) {
            for (DayInformation dayInformation : productInformation.getDayInformationList()) {
                if (dayInformation.getDayNumber() == numberOfDays) {
                    String strProvideAgeGroupText = provideAgeGroupText(productInformation.getAgeGroup(), couchbaseResourceManager);
                    Iterator it = partyMixItems.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((PartyMixItem) next).getAgeGroup() != productInformation.getAgeGroup());
                    PartyMixItem partyMixItem = (PartyMixItem) next;
                    if (partyMixItem != null) {
                        partyMixItem.setProductInstanceId(dayInformation.getProductInstanceId());
                        partyMixItem.setAgeGroupText(strProvideAgeGroupText);
                        partyMixItem.setVisualPrice(dayInformation.getNonVariableProductPricing().getSubtotal());
                        partyMixItem.setProductPricing(dayInformation.getNonVariableProductPricing());
                        partyMixItem.setStartAge(productInformation.getAgeGroup().getStartAge());
                    }
                }
            }
        }
        return partyMixItems;
    }
}
