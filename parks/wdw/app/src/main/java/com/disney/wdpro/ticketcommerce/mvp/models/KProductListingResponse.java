package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.KTicketDay;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.MobileDescription;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.SectionContent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 02\u00020\u0001:\u0002/0B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR1\u0010\f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0007\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0012R\u001f\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR%\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017j\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001`\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020!\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u000bR\u0013\u0010#\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001f\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020'\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u000bR\u0013\u0010)\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0013\u0010+\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0019\u0010-\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001f¨\u00061"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse;", "", "builder", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse$Builder;", "<init>", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse$Builder;)V", "mobilePolicyMap", "", "", "Lcom/disney/wdpro/ticketcommerce/mvp/models/MobilePolicy;", "getMobilePolicyMap", "()Ljava/util/Map;", "mobileDescriptions", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/MobileDescription;", "getMobileDescriptions", "isContentMissing", "", "()Z", "ticketCards", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductCard;", "getTicketCards", "ticketDays", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KTicketDay;", "Lkotlin/collections/ArrayList;", "getTicketDays", "()Ljava/util/ArrayList;", "themeParkData", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KThemeParkData;", "getThemeParkData", "()Ljava/util/List;", "features", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Feature;", "getFeatures", TicketsAndPassesConstants.KEY_AFFILIATION, "getAffiliation", "()Ljava/lang/String;", "mobileContent", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/SectionContent;", "getMobileContent", "canUseStartDateTime", "getCanUseStartDateTime", "canUseEndDateTime", "getCanUseEndDateTime", "productList", "getProductList", "Builder", "Companion", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KProductListingResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String affiliation;

    @Nullable
    private final String canUseEndDateTime;

    @Nullable
    private final String canUseStartDateTime;

    @Nullable
    private final Map<String, Feature> features;
    private final boolean isContentMissing;

    @Nullable
    private final Map<String, SectionContent> mobileContent;

    @Nullable
    private final Map<String, Map<String, List<MobileDescription>>> mobileDescriptions;

    @Nullable
    private final Map<String, MobilePolicy> mobilePolicyMap;

    @Nullable
    private final List<String> productList;

    @Nullable
    private final List<KThemeParkData> themeParkData;

    @Nullable
    private final Map<String, KProductCard> ticketCards;

    @Nullable
    private final ArrayList<KTicketDay> ticketDays;

    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010?\u001a\u00020\u00002\u001a\u0010@\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007J\u001c\u0010A\u001a\u00020\u00002\u0014\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rJ\u001c\u0010B\u001a\u00020\u00002\u0014\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0015\u0018\u00010\rJ.\u0010C\u001a\u00020\u00002&\u0010@\u001a\"\u0012\u0004\u0012\u00020\u000e\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\r\u0018\u00010\rJ\u000e\u0010D\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u001eJ\u0016\u0010E\u001a\u00020\u00002\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u0019J\u001c\u0010F\u001a\u00020\u00002\u0014\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020*\u0018\u00010\rJ\u0010\u0010G\u001a\u00020\u00002\b\u0010@\u001a\u0004\u0018\u00010\u000eJ\u001c\u0010H\u001a\u00020\u00002\u0014\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000203\u0018\u00010\rJ\u001a\u0010I\u001a\u00020\u00002\b\u0010J\u001a\u0004\u0018\u00010\u000e2\b\u0010K\u001a\u0004\u0018\u00010\u000eJ\u0016\u0010L\u001a\u00020\u00002\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0019J\u0006\u0010M\u001a\u00020NR.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0015\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R:\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\u000e\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\r\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020*\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0011\"\u0004\b,\u0010\u0013R\u001c\u0010-\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000203\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0011\"\u0004\b5\u0010\u0013R\u001c\u00106\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010/\"\u0004\b8\u00101R\u001c\u00109\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010/\"\u0004\b;\u00101R\"\u0010<\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010&\"\u0004\b>\u0010(¨\u0006O"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse$Builder;", "", "<init>", "()V", "ticketDays", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KTicketDay;", "Lkotlin/collections/ArrayList;", "getTicketDays", "()Ljava/util/ArrayList;", "setTicketDays", "(Ljava/util/ArrayList;)V", "ticketCards", "", "", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductCard;", "getTicketCards", "()Ljava/util/Map;", "setTicketCards", "(Ljava/util/Map;)V", "mobilePolicyMap", "Lcom/disney/wdpro/ticketcommerce/mvp/models/MobilePolicy;", "getMobilePolicyMap", "setMobilePolicyMap", "mobileDescriptions", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/MobileDescription;", "getMobileDescriptions", "setMobileDescriptions", "contentMissing", "", "getContentMissing", "()Z", "setContentMissing", "(Z)V", "themeParkData", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KThemeParkData;", "getThemeParkData", "()Ljava/util/List;", "setThemeParkData", "(Ljava/util/List;)V", "features", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Feature;", "getFeatures", "setFeatures", TicketsAndPassesConstants.KEY_AFFILIATION, "getAffiliation", "()Ljava/lang/String;", "setAffiliation", "(Ljava/lang/String;)V", "mobileContent", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/SectionContent;", "getMobileContent", "setMobileContent", "canUseStartDateTime", "getCanUseStartDateTime", "setCanUseStartDateTime", "canUseEndDateTime", "getCanUseEndDateTime", "setCanUseEndDateTime", "productList", "getProductList", "setProductList", "withTicketDays", "val", "withTicketCards", "withMobilePolicyMap", "withMobileDescriptions", "withContentMissing", "withThemeParkData", "withFeatures", "withAffiliation", "withMobileContent", "withCanUseDates", "startDate", "endDate", "withProductList", "build", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @Nullable
        private String affiliation;

        @Nullable
        private String canUseEndDateTime;

        @Nullable
        private String canUseStartDateTime;
        private boolean contentMissing;

        @Nullable
        private Map<String, ? extends Feature> features;

        @Nullable
        private Map<String, SectionContent> mobileContent;

        @Nullable
        private Map<String, ? extends Map<String, ? extends List<? extends MobileDescription>>> mobileDescriptions;

        @Nullable
        private Map<String, ? extends MobilePolicy> mobilePolicyMap;

        @Nullable
        private List<String> productList;

        @Nullable
        private List<KThemeParkData> themeParkData;

        @Nullable
        private Map<String, KProductCard> ticketCards;

        @Nullable
        private ArrayList<KTicketDay> ticketDays;

        @NotNull
        public final KProductListingResponse build() {
            return new KProductListingResponse(this, null);
        }

        @Nullable
        public final String getAffiliation() {
            return this.affiliation;
        }

        @Nullable
        public final String getCanUseEndDateTime() {
            return this.canUseEndDateTime;
        }

        @Nullable
        public final String getCanUseStartDateTime() {
            return this.canUseStartDateTime;
        }

        public final boolean getContentMissing() {
            return this.contentMissing;
        }

        @Nullable
        public final Map<String, Feature> getFeatures() {
            return this.features;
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
        public final Map<String, MobilePolicy> getMobilePolicyMap() {
            return this.mobilePolicyMap;
        }

        @Nullable
        public final List<String> getProductList() {
            return this.productList;
        }

        @Nullable
        public final List<KThemeParkData> getThemeParkData() {
            return this.themeParkData;
        }

        @Nullable
        public final Map<String, KProductCard> getTicketCards() {
            return this.ticketCards;
        }

        @Nullable
        public final ArrayList<KTicketDay> getTicketDays() {
            return this.ticketDays;
        }

        public final void setAffiliation(@Nullable String str) {
            this.affiliation = str;
        }

        public final void setCanUseEndDateTime(@Nullable String str) {
            this.canUseEndDateTime = str;
        }

        public final void setCanUseStartDateTime(@Nullable String str) {
            this.canUseStartDateTime = str;
        }

        public final void setContentMissing(boolean z) {
            this.contentMissing = z;
        }

        public final void setFeatures(@Nullable Map<String, ? extends Feature> map) {
            this.features = map;
        }

        public final void setMobileContent(@Nullable Map<String, SectionContent> map) {
            this.mobileContent = map;
        }

        public final void setMobileDescriptions(@Nullable Map<String, ? extends Map<String, ? extends List<? extends MobileDescription>>> map) {
            this.mobileDescriptions = map;
        }

        public final void setMobilePolicyMap(@Nullable Map<String, ? extends MobilePolicy> map) {
            this.mobilePolicyMap = map;
        }

        public final void setProductList(@Nullable List<String> list) {
            this.productList = list;
        }

        public final void setThemeParkData(@Nullable List<KThemeParkData> list) {
            this.themeParkData = list;
        }

        public final void setTicketCards(@Nullable Map<String, KProductCard> map) {
            this.ticketCards = map;
        }

        public final void setTicketDays(@Nullable ArrayList<KTicketDay> arrayList) {
            this.ticketDays = arrayList;
        }

        @NotNull
        public final Builder withAffiliation(@Nullable String val) {
            this.affiliation = val;
            return this;
        }

        @NotNull
        public final Builder withCanUseDates(@Nullable String startDate, @Nullable String endDate) {
            this.canUseStartDateTime = startDate;
            this.canUseEndDateTime = endDate;
            return this;
        }

        @NotNull
        public final Builder withContentMissing(boolean val) {
            this.contentMissing = val;
            return this;
        }

        @NotNull
        public final Builder withFeatures(@Nullable Map<String, ? extends Feature> val) {
            this.features = val;
            return this;
        }

        @NotNull
        public final Builder withMobileContent(@Nullable Map<String, SectionContent> val) {
            this.mobileContent = val;
            return this;
        }

        @NotNull
        public final Builder withMobileDescriptions(@Nullable Map<String, ? extends Map<String, ? extends List<? extends MobileDescription>>> val) {
            this.mobileDescriptions = val;
            return this;
        }

        @NotNull
        public final Builder withMobilePolicyMap(@Nullable Map<String, ? extends MobilePolicy> val) {
            this.mobilePolicyMap = val;
            return this;
        }

        @NotNull
        public final Builder withProductList(@Nullable List<String> val) {
            this.productList = val;
            return this;
        }

        @NotNull
        public final Builder withThemeParkData(@Nullable List<KThemeParkData> val) {
            this.themeParkData = val;
            return this;
        }

        @NotNull
        public final Builder withTicketCards(@Nullable Map<String, KProductCard> val) {
            this.ticketCards = val;
            return this;
        }

        @NotNull
        public final Builder withTicketDays(@Nullable ArrayList<KTicketDay> val) {
            this.ticketDays = val;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse$Companion;", "", "<init>", "()V", "newBuilder", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductListingResponse$Builder;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder newBuilder() {
            return new Builder();
        }

        private Companion() {
        }
    }

    public /* synthetic */ KProductListingResponse(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @JvmStatic
    @NotNull
    public static final Builder newBuilder() {
        return INSTANCE.newBuilder();
    }

    @Nullable
    public final String getAffiliation() {
        return this.affiliation;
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
    public final Map<String, Feature> getFeatures() {
        return this.features;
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
    public final Map<String, MobilePolicy> getMobilePolicyMap() {
        return this.mobilePolicyMap;
    }

    @Nullable
    public final List<String> getProductList() {
        return this.productList;
    }

    @Nullable
    public final List<KThemeParkData> getThemeParkData() {
        return this.themeParkData;
    }

    @Nullable
    public final Map<String, KProductCard> getTicketCards() {
        return this.ticketCards;
    }

    @Nullable
    public final ArrayList<KTicketDay> getTicketDays() {
        return this.ticketDays;
    }

    /* JADX INFO: renamed from: isContentMissing, reason: from getter */
    public final boolean getIsContentMissing() {
        return this.isContentMissing;
    }

    private KProductListingResponse(Builder builder) {
        this.ticketDays = builder.getTicketDays();
        this.mobilePolicyMap = builder.getMobilePolicyMap();
        this.mobileDescriptions = builder.getMobileDescriptions();
        this.isContentMissing = builder.getContentMissing();
        this.ticketCards = builder.getTicketCards();
        this.themeParkData = builder.getThemeParkData();
        this.features = builder.getFeatures();
        this.affiliation = builder.getAffiliation();
        this.mobileContent = builder.getMobileContent();
        this.canUseStartDateTime = builder.getCanUseStartDateTime();
        this.canUseEndDateTime = builder.getCanUseEndDateTime();
        this.productList = builder.getProductList();
    }
}
