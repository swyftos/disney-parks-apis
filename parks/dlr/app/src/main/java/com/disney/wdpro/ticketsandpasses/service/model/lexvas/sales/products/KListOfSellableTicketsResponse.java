package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Category;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Policy;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bá\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u000b\u0012\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e\u0018\u00010\r\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0016\u0012\u001c\b\u0002\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u000b\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#\u0012\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020&\u0018\u00010\r\u0012(\b\u0002\u0010'\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0#0\r\u0018\u00010\r\u0012\u0016\b\u0002\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020*\u0018\u00010\r\u0012\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020,\u0018\u00010\r¢\u0006\u0004\b-\u0010.J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u001d\u0010U\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000bHÆ\u0003J\u0017\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0017\u0010W\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0010\u0010[\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010?J\u0010\u0010\\\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010?J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010a\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u000bHÆ\u0003J\u0017\u0010b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e\u0018\u00010\rHÆ\u0003J\u0010\u0010c\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010?J\u0010\u0010d\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010?J\u001d\u0010e\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u000bHÆ\u0003J\u0011\u0010f\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#HÆ\u0003J\u0017\u0010g\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020&\u0018\u00010\rHÆ\u0003J)\u0010h\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0#0\r\u0018\u00010\rHÆ\u0003J\u0017\u0010i\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020*\u0018\u00010\rHÆ\u0003J\u0017\u0010j\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020,\u0018\u00010\rHÆ\u0003Jè\u0003\u0010k\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u000b2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e\u0018\u00010\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00162\u001c\b\u0002\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u000b2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020&\u0018\u00010\r2(\b\u0002\u0010'\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0#0\r\u0018\u00010\r2\u0016\b\u0002\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020*\u0018\u00010\r2\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020,\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010lJ\u0013\u0010m\u001a\u00020\u00162\b\u0010n\u001a\u0004\u0018\u00010oHÖ\u0003J\t\u0010p\u001a\u00020qHÖ\u0001J\t\u0010r\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R%\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b9\u00108R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u00100R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00100R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010@\u001a\u0004\b>\u0010?R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010@\u001a\u0004\bA\u0010?R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u00100R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u00100R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u00100R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u00100R%\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u000b¢\u0006\b\n\u0000\u001a\u0004\bF\u00106R\u001f\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bG\u00108R\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010@\u001a\u0004\bH\u0010?R\u0015\u0010 \u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010@\u001a\u0004\bI\u0010?R%\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u000b¢\u0006\b\n\u0000\u001a\u0004\bJ\u00106R\u0019\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u001f\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020&\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bM\u00108R1\u0010'\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0#0\r\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bN\u00108R\u001f\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020*\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bO\u00108R\u001f\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020,\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bP\u00108¨\u0006s"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KListOfSellableTicketsResponse;", "Ljava/io/Serializable;", "storeId", "", "bookingContextId", "destinationId", "discountGroup", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KDiscountGroup;", "ticketDays", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KTicketDay;", "Lkotlin/collections/ArrayList;", "products", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KProductData;", "descriptions", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Description;", TicketsAndPassesConstants.KEY_ID, "name", "category", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/model/Category;", "soldOut", "", "sellable", "canUseStartDateTime", "canUseEndDateTime", "sellableStartDateTime", "sellableEndDateTime", "featureIds", "policies", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/model/Policy;", "marketable", "hasBlockoutDates", "blockoutDates", "themeParks", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KThemeParkInformation;", "mobilePolicies", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/Policies;", "mobileDescriptions", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/MobileDescription;", "mobileContent", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/SectionContent;", "features", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Feature;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KDiscountGroup;Ljava/util/ArrayList;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/model/Category;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/ArrayList;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getStoreId", "()Ljava/lang/String;", "getBookingContextId", "getDestinationId", "getDiscountGroup", "()Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KDiscountGroup;", "getTicketDays", "()Ljava/util/ArrayList;", "getProducts", "()Ljava/util/Map;", "getDescriptions", "getId", "getName", "getCategory", "()Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/model/Category;", "getSoldOut", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSellable", "getCanUseStartDateTime", "getCanUseEndDateTime", "getSellableStartDateTime", "getSellableEndDateTime", "getFeatureIds", "getPolicies", "getMarketable", "getHasBlockoutDates", "getBlockoutDates", "getThemeParks", "()Ljava/util/List;", "getMobilePolicies", "getMobileDescriptions", "getMobileContent", "getFeatures", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KDiscountGroup;Ljava/util/ArrayList;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/model/Category;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/ArrayList;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KListOfSellableTicketsResponse;", "equals", "other", "", "hashCode", "", "toString", "tickets-and-passes-client-services_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final /* data */ class KListOfSellableTicketsResponse implements Serializable {

    @Nullable
    private final ArrayList<String> blockoutDates;

    @Nullable
    private final String bookingContextId;

    @Nullable
    private final String canUseEndDateTime;

    @Nullable
    private final String canUseStartDateTime;

    @Nullable
    private final Category category;

    @Nullable
    private final Map<String, com.disney.wdpro.ticketsandpasses.service.model.evas.Description> descriptions;

    @Nullable
    private final String destinationId;

    @Nullable
    private final KDiscountGroup discountGroup;

    @Nullable
    private final ArrayList<String> featureIds;

    @Nullable
    private final Map<String, Feature> features;

    @Nullable
    private final Boolean hasBlockoutDates;

    @Nullable
    private final String id;

    @Nullable
    private final Boolean marketable;

    @Nullable
    private final Map<String, SectionContent> mobileContent;

    @Nullable
    private final Map<String, Map<String, List<MobileDescription>>> mobileDescriptions;

    @Nullable
    private final Map<String, Policies> mobilePolicies;

    @Nullable
    private final String name;

    @Nullable
    private final Map<String, Policy> policies;

    @Nullable
    private final Map<String, KProductData> products;

    @Nullable
    private final Boolean sellable;

    @Nullable
    private final String sellableEndDateTime;

    @Nullable
    private final String sellableStartDateTime;

    @Nullable
    private final Boolean soldOut;

    @Nullable
    private final String storeId;

    @Nullable
    private final List<KThemeParkInformation> themeParks;

    @Nullable
    private final ArrayList<KTicketDay> ticketDays;

    public KListOfSellableTicketsResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KListOfSellableTicketsResponse copy$default(KListOfSellableTicketsResponse kListOfSellableTicketsResponse, String str, String str2, String str3, KDiscountGroup kDiscountGroup, ArrayList arrayList, Map map, Map map2, String str4, String str5, Category category, Boolean bool, Boolean bool2, String str6, String str7, String str8, String str9, ArrayList arrayList2, Map map3, Boolean bool3, Boolean bool4, ArrayList arrayList3, List list, Map map4, Map map5, Map map6, Map map7, int i, Object obj) {
        Map map8;
        Map map9;
        String str10 = (i & 1) != 0 ? kListOfSellableTicketsResponse.storeId : str;
        String str11 = (i & 2) != 0 ? kListOfSellableTicketsResponse.bookingContextId : str2;
        String str12 = (i & 4) != 0 ? kListOfSellableTicketsResponse.destinationId : str3;
        KDiscountGroup kDiscountGroup2 = (i & 8) != 0 ? kListOfSellableTicketsResponse.discountGroup : kDiscountGroup;
        ArrayList arrayList4 = (i & 16) != 0 ? kListOfSellableTicketsResponse.ticketDays : arrayList;
        Map map10 = (i & 32) != 0 ? kListOfSellableTicketsResponse.products : map;
        Map map11 = (i & 64) != 0 ? kListOfSellableTicketsResponse.descriptions : map2;
        String str13 = (i & 128) != 0 ? kListOfSellableTicketsResponse.id : str4;
        String str14 = (i & 256) != 0 ? kListOfSellableTicketsResponse.name : str5;
        Category category2 = (i & 512) != 0 ? kListOfSellableTicketsResponse.category : category;
        Boolean bool5 = (i & 1024) != 0 ? kListOfSellableTicketsResponse.soldOut : bool;
        Boolean bool6 = (i & 2048) != 0 ? kListOfSellableTicketsResponse.sellable : bool2;
        String str15 = (i & 4096) != 0 ? kListOfSellableTicketsResponse.canUseStartDateTime : str6;
        String str16 = (i & 8192) != 0 ? kListOfSellableTicketsResponse.canUseEndDateTime : str7;
        String str17 = str10;
        String str18 = (i & 16384) != 0 ? kListOfSellableTicketsResponse.sellableStartDateTime : str8;
        String str19 = (i & 32768) != 0 ? kListOfSellableTicketsResponse.sellableEndDateTime : str9;
        ArrayList arrayList5 = (i & 65536) != 0 ? kListOfSellableTicketsResponse.featureIds : arrayList2;
        Map map12 = (i & 131072) != 0 ? kListOfSellableTicketsResponse.policies : map3;
        Boolean bool7 = (i & 262144) != 0 ? kListOfSellableTicketsResponse.marketable : bool3;
        Boolean bool8 = (i & 524288) != 0 ? kListOfSellableTicketsResponse.hasBlockoutDates : bool4;
        ArrayList arrayList6 = (i & 1048576) != 0 ? kListOfSellableTicketsResponse.blockoutDates : arrayList3;
        List list2 = (i & 2097152) != 0 ? kListOfSellableTicketsResponse.themeParks : list;
        Map map13 = (i & 4194304) != 0 ? kListOfSellableTicketsResponse.mobilePolicies : map4;
        Map map14 = (i & 8388608) != 0 ? kListOfSellableTicketsResponse.mobileDescriptions : map5;
        Map map15 = (i & 16777216) != 0 ? kListOfSellableTicketsResponse.mobileContent : map6;
        if ((i & 33554432) != 0) {
            map9 = map15;
            map8 = kListOfSellableTicketsResponse.features;
        } else {
            map8 = map7;
            map9 = map15;
        }
        return kListOfSellableTicketsResponse.copy(str17, str11, str12, kDiscountGroup2, arrayList4, map10, map11, str13, str14, category2, bool5, bool6, str15, str16, str18, str19, arrayList5, map12, bool7, bool8, arrayList6, list2, map13, map14, map9, map8);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Category getCategory() {
        return this.category;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getSoldOut() {
        return this.soldOut;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getSellable() {
        return this.sellable;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCanUseStartDateTime() {
        return this.canUseStartDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCanUseEndDateTime() {
        return this.canUseEndDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSellableStartDateTime() {
        return this.sellableStartDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSellableEndDateTime() {
        return this.sellableEndDateTime;
    }

    @Nullable
    public final ArrayList<String> component17() {
        return this.featureIds;
    }

    @Nullable
    public final Map<String, Policy> component18() {
        return this.policies;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getMarketable() {
        return this.marketable;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBookingContextId() {
        return this.bookingContextId;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Boolean getHasBlockoutDates() {
        return this.hasBlockoutDates;
    }

    @Nullable
    public final ArrayList<String> component21() {
        return this.blockoutDates;
    }

    @Nullable
    public final List<KThemeParkInformation> component22() {
        return this.themeParks;
    }

    @Nullable
    public final Map<String, Policies> component23() {
        return this.mobilePolicies;
    }

    @Nullable
    public final Map<String, Map<String, List<MobileDescription>>> component24() {
        return this.mobileDescriptions;
    }

    @Nullable
    public final Map<String, SectionContent> component25() {
        return this.mobileContent;
    }

    @Nullable
    public final Map<String, Feature> component26() {
        return this.features;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDestinationId() {
        return this.destinationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final KDiscountGroup getDiscountGroup() {
        return this.discountGroup;
    }

    @Nullable
    public final ArrayList<KTicketDay> component5() {
        return this.ticketDays;
    }

    @Nullable
    public final Map<String, KProductData> component6() {
        return this.products;
    }

    @Nullable
    public final Map<String, com.disney.wdpro.ticketsandpasses.service.model.evas.Description> component7() {
        return this.descriptions;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final KListOfSellableTicketsResponse copy(@Nullable String storeId, @Nullable String bookingContextId, @Nullable String destinationId, @Nullable KDiscountGroup discountGroup, @Nullable ArrayList<KTicketDay> ticketDays, @Nullable Map<String, KProductData> products, @Nullable Map<String, ? extends com.disney.wdpro.ticketsandpasses.service.model.evas.Description> descriptions, @Nullable String id, @Nullable String name, @Nullable Category category, @Nullable Boolean soldOut, @Nullable Boolean sellable, @Nullable String canUseStartDateTime, @Nullable String canUseEndDateTime, @Nullable String sellableStartDateTime, @Nullable String sellableEndDateTime, @Nullable ArrayList<String> featureIds, @Nullable Map<String, ? extends Policy> policies, @Nullable Boolean marketable, @Nullable Boolean hasBlockoutDates, @Nullable ArrayList<String> blockoutDates, @Nullable List<KThemeParkInformation> themeParks, @Nullable Map<String, ? extends Policies> mobilePolicies, @Nullable Map<String, ? extends Map<String, ? extends List<? extends MobileDescription>>> mobileDescriptions, @Nullable Map<String, SectionContent> mobileContent, @Nullable Map<String, ? extends Feature> features) {
        return new KListOfSellableTicketsResponse(storeId, bookingContextId, destinationId, discountGroup, ticketDays, products, descriptions, id, name, category, soldOut, sellable, canUseStartDateTime, canUseEndDateTime, sellableStartDateTime, sellableEndDateTime, featureIds, policies, marketable, hasBlockoutDates, blockoutDates, themeParks, mobilePolicies, mobileDescriptions, mobileContent, features);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KListOfSellableTicketsResponse)) {
            return false;
        }
        KListOfSellableTicketsResponse kListOfSellableTicketsResponse = (KListOfSellableTicketsResponse) other;
        return Intrinsics.areEqual(this.storeId, kListOfSellableTicketsResponse.storeId) && Intrinsics.areEqual(this.bookingContextId, kListOfSellableTicketsResponse.bookingContextId) && Intrinsics.areEqual(this.destinationId, kListOfSellableTicketsResponse.destinationId) && Intrinsics.areEqual(this.discountGroup, kListOfSellableTicketsResponse.discountGroup) && Intrinsics.areEqual(this.ticketDays, kListOfSellableTicketsResponse.ticketDays) && Intrinsics.areEqual(this.products, kListOfSellableTicketsResponse.products) && Intrinsics.areEqual(this.descriptions, kListOfSellableTicketsResponse.descriptions) && Intrinsics.areEqual(this.id, kListOfSellableTicketsResponse.id) && Intrinsics.areEqual(this.name, kListOfSellableTicketsResponse.name) && Intrinsics.areEqual(this.category, kListOfSellableTicketsResponse.category) && Intrinsics.areEqual(this.soldOut, kListOfSellableTicketsResponse.soldOut) && Intrinsics.areEqual(this.sellable, kListOfSellableTicketsResponse.sellable) && Intrinsics.areEqual(this.canUseStartDateTime, kListOfSellableTicketsResponse.canUseStartDateTime) && Intrinsics.areEqual(this.canUseEndDateTime, kListOfSellableTicketsResponse.canUseEndDateTime) && Intrinsics.areEqual(this.sellableStartDateTime, kListOfSellableTicketsResponse.sellableStartDateTime) && Intrinsics.areEqual(this.sellableEndDateTime, kListOfSellableTicketsResponse.sellableEndDateTime) && Intrinsics.areEqual(this.featureIds, kListOfSellableTicketsResponse.featureIds) && Intrinsics.areEqual(this.policies, kListOfSellableTicketsResponse.policies) && Intrinsics.areEqual(this.marketable, kListOfSellableTicketsResponse.marketable) && Intrinsics.areEqual(this.hasBlockoutDates, kListOfSellableTicketsResponse.hasBlockoutDates) && Intrinsics.areEqual(this.blockoutDates, kListOfSellableTicketsResponse.blockoutDates) && Intrinsics.areEqual(this.themeParks, kListOfSellableTicketsResponse.themeParks) && Intrinsics.areEqual(this.mobilePolicies, kListOfSellableTicketsResponse.mobilePolicies) && Intrinsics.areEqual(this.mobileDescriptions, kListOfSellableTicketsResponse.mobileDescriptions) && Intrinsics.areEqual(this.mobileContent, kListOfSellableTicketsResponse.mobileContent) && Intrinsics.areEqual(this.features, kListOfSellableTicketsResponse.features);
    }

    @Nullable
    public final ArrayList<String> getBlockoutDates() {
        return this.blockoutDates;
    }

    @Nullable
    public final String getBookingContextId() {
        return this.bookingContextId;
    }

    @Nullable
    public final String getCanUseEndDateTime() {
        return this.canUseEndDateTime;
    }

    @Nullable
    public final String getCanUseStartDateTime() {
        return this.canUseStartDateTime;
    }

    @Nullable
    public final Category getCategory() {
        return this.category;
    }

    @Nullable
    public final Map<String, com.disney.wdpro.ticketsandpasses.service.model.evas.Description> getDescriptions() {
        return this.descriptions;
    }

    @Nullable
    public final String getDestinationId() {
        return this.destinationId;
    }

    @Nullable
    public final KDiscountGroup getDiscountGroup() {
        return this.discountGroup;
    }

    @Nullable
    public final ArrayList<String> getFeatureIds() {
        return this.featureIds;
    }

    @Nullable
    public final Map<String, Feature> getFeatures() {
        return this.features;
    }

    @Nullable
    public final Boolean getHasBlockoutDates() {
        return this.hasBlockoutDates;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Boolean getMarketable() {
        return this.marketable;
    }

    @Nullable
    public final Map<String, SectionContent> getMobileContent() {
        return this.mobileContent;
    }

    @Nullable
    public final Map<String, Map<String, List<MobileDescription>>> getMobileDescriptions() {
        return this.mobileDescriptions;
    }

    @Nullable
    public final Map<String, Policies> getMobilePolicies() {
        return this.mobilePolicies;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Map<String, Policy> getPolicies() {
        return this.policies;
    }

    @Nullable
    public final Map<String, KProductData> getProducts() {
        return this.products;
    }

    @Nullable
    public final Boolean getSellable() {
        return this.sellable;
    }

    @Nullable
    public final String getSellableEndDateTime() {
        return this.sellableEndDateTime;
    }

    @Nullable
    public final String getSellableStartDateTime() {
        return this.sellableStartDateTime;
    }

    @Nullable
    public final Boolean getSoldOut() {
        return this.soldOut;
    }

    @Nullable
    public final String getStoreId() {
        return this.storeId;
    }

    @Nullable
    public final List<KThemeParkInformation> getThemeParks() {
        return this.themeParks;
    }

    @Nullable
    public final ArrayList<KTicketDay> getTicketDays() {
        return this.ticketDays;
    }

    public int hashCode() {
        String str = this.storeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bookingContextId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.destinationId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        KDiscountGroup kDiscountGroup = this.discountGroup;
        int iHashCode4 = (iHashCode3 + (kDiscountGroup == null ? 0 : kDiscountGroup.hashCode())) * 31;
        ArrayList<KTicketDay> arrayList = this.ticketDays;
        int iHashCode5 = (iHashCode4 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Map<String, KProductData> map = this.products;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, com.disney.wdpro.ticketsandpasses.service.model.evas.Description> map2 = this.descriptions;
        int iHashCode7 = (iHashCode6 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str4 = this.id;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Category category = this.category;
        int iHashCode10 = (iHashCode9 + (category == null ? 0 : category.hashCode())) * 31;
        Boolean bool = this.soldOut;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.sellable;
        int iHashCode12 = (iHashCode11 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.canUseStartDateTime;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.canUseEndDateTime;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.sellableStartDateTime;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.sellableEndDateTime;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.featureIds;
        int iHashCode17 = (iHashCode16 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        Map<String, Policy> map3 = this.policies;
        int iHashCode18 = (iHashCode17 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Boolean bool3 = this.marketable;
        int iHashCode19 = (iHashCode18 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.hasBlockoutDates;
        int iHashCode20 = (iHashCode19 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        ArrayList<String> arrayList3 = this.blockoutDates;
        int iHashCode21 = (iHashCode20 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        List<KThemeParkInformation> list = this.themeParks;
        int iHashCode22 = (iHashCode21 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Policies> map4 = this.mobilePolicies;
        int iHashCode23 = (iHashCode22 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, Map<String, List<MobileDescription>>> map5 = this.mobileDescriptions;
        int iHashCode24 = (iHashCode23 + (map5 == null ? 0 : map5.hashCode())) * 31;
        Map<String, SectionContent> map6 = this.mobileContent;
        int iHashCode25 = (iHashCode24 + (map6 == null ? 0 : map6.hashCode())) * 31;
        Map<String, Feature> map7 = this.features;
        return iHashCode25 + (map7 != null ? map7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "KListOfSellableTicketsResponse(storeId=" + this.storeId + ", bookingContextId=" + this.bookingContextId + ", destinationId=" + this.destinationId + ", discountGroup=" + this.discountGroup + ", ticketDays=" + this.ticketDays + ", products=" + this.products + ", descriptions=" + this.descriptions + ", id=" + this.id + ", name=" + this.name + ", category=" + this.category + ", soldOut=" + this.soldOut + ", sellable=" + this.sellable + ", canUseStartDateTime=" + this.canUseStartDateTime + ", canUseEndDateTime=" + this.canUseEndDateTime + ", sellableStartDateTime=" + this.sellableStartDateTime + ", sellableEndDateTime=" + this.sellableEndDateTime + ", featureIds=" + this.featureIds + ", policies=" + this.policies + ", marketable=" + this.marketable + ", hasBlockoutDates=" + this.hasBlockoutDates + ", blockoutDates=" + this.blockoutDates + ", themeParks=" + this.themeParks + ", mobilePolicies=" + this.mobilePolicies + ", mobileDescriptions=" + this.mobileDescriptions + ", mobileContent=" + this.mobileContent + ", features=" + this.features + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KListOfSellableTicketsResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable KDiscountGroup kDiscountGroup, @Nullable ArrayList<KTicketDay> arrayList, @Nullable Map<String, KProductData> map, @Nullable Map<String, ? extends com.disney.wdpro.ticketsandpasses.service.model.evas.Description> map2, @Nullable String str4, @Nullable String str5, @Nullable Category category, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable ArrayList<String> arrayList2, @Nullable Map<String, ? extends Policy> map3, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable ArrayList<String> arrayList3, @Nullable List<KThemeParkInformation> list, @Nullable Map<String, ? extends Policies> map4, @Nullable Map<String, ? extends Map<String, ? extends List<? extends MobileDescription>>> map5, @Nullable Map<String, SectionContent> map6, @Nullable Map<String, ? extends Feature> map7) {
        this.storeId = str;
        this.bookingContextId = str2;
        this.destinationId = str3;
        this.discountGroup = kDiscountGroup;
        this.ticketDays = arrayList;
        this.products = map;
        this.descriptions = map2;
        this.id = str4;
        this.name = str5;
        this.category = category;
        this.soldOut = bool;
        this.sellable = bool2;
        this.canUseStartDateTime = str6;
        this.canUseEndDateTime = str7;
        this.sellableStartDateTime = str8;
        this.sellableEndDateTime = str9;
        this.featureIds = arrayList2;
        this.policies = map3;
        this.marketable = bool3;
        this.hasBlockoutDates = bool4;
        this.blockoutDates = arrayList3;
        this.themeParks = list;
        this.mobilePolicies = map4;
        this.mobileDescriptions = map5;
        this.mobileContent = map6;
        this.features = map7;
    }

    public /* synthetic */ KListOfSellableTicketsResponse(String str, String str2, String str3, KDiscountGroup kDiscountGroup, ArrayList arrayList, Map map, Map map2, String str4, String str5, Category category, Boolean bool, Boolean bool2, String str6, String str7, String str8, String str9, ArrayList arrayList2, Map map3, Boolean bool3, Boolean bool4, ArrayList arrayList3, List list, Map map4, Map map5, Map map6, Map map7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : kDiscountGroup, (i & 16) != 0 ? null : arrayList, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : map2, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : category, (i & 1024) != 0 ? Boolean.FALSE : bool, (i & 2048) != 0 ? Boolean.FALSE : bool2, (i & 4096) != 0 ? null : str6, (i & 8192) != 0 ? null : str7, (i & 16384) != 0 ? null : str8, (i & 32768) != 0 ? null : str9, (i & 65536) != 0 ? null : arrayList2, (i & 131072) != 0 ? null : map3, (i & 262144) != 0 ? Boolean.FALSE : bool3, (i & 524288) != 0 ? Boolean.FALSE : bool4, (i & 1048576) != 0 ? null : arrayList3, (i & 2097152) != 0 ? null : list, (i & 4194304) != 0 ? null : map4, (i & 8388608) != 0 ? null : map5, (i & 16777216) != 0 ? null : map6, (i & 33554432) != 0 ? null : map7);
    }
}
