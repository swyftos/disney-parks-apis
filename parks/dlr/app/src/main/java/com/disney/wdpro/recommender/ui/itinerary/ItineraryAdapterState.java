package com.disney.wdpro.recommender.ui.itinerary;

import android.annotation.SuppressLint;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.cms.database.dto.model.ExperienceCategoryData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.MustDosGroupTypeData;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.utils.RecommenderImageUtils;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtilsKt;
import com.disney.wdpro.recommender.core.utils.StringUtils;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.ui.common.DividerHorizontalLineAdapter;
import com.disney.wdpro.recommender.ui.itinerary.genie_plus.factory.RecommenderGpReminderUiItemFactoryProvider;
import com.disney.wdpro.recommender.ui.itinerary.ll_bundle_banner.RecommenderLLBundleBannerAdapter;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGpPurchaseReminderSectionContent;
import com.disney.wdpro.recommender.ui.model.transformer.PreArrivalExistingItemDecorator;
import com.disney.wdpro.recommender.ui.model.transformer.PreArrivalMustDoItemDecorator;
import com.disney.wdpro.recommender.ui.model.transformer.PreArrivalRecommendedItemDecorator;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0005H\u0004J\b\u0010\n\u001a\u00020\u0005H\u0004\u0082\u0001\b\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState;", "", "<init>", "()V", "buildAdapterItemsList", "", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addHeaders", "addFooters", "Stub", "NotOnboardedNoExistingPlans", "NotOnboardedExistingPlansOnly", "NotOnboardedPreArrival", "NotOnboardedDayOf", "OnboardedDayOf", "NoItinerary", "OnboardedPreArrival", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$NoItinerary;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$NotOnboardedDayOf;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$NotOnboardedExistingPlansOnly;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$NotOnboardedNoExistingPlans;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$NotOnboardedPreArrival;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$OnboardedDayOf;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$OnboardedPreArrival;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$Stub;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public abstract class ItineraryAdapterState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$NoItinerary;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState;", "<init>", "()V", "buildAdapterItemsList", "", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class NoItinerary extends ItineraryAdapterState {
        public static final int $stable = 0;

        @NotNull
        public static final NoItinerary INSTANCE = new NoItinerary();

        private NoItinerary() {
            super(null);
        }

        @Override // com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState
        @Nullable
        public Object buildAdapterItemsList(@NotNull ItineraryAdapter itineraryAdapter, @NotNull Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$NotOnboardedDayOf;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState;", "<init>", "()V", "buildAdapterItemsList", "", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class NotOnboardedDayOf extends ItineraryAdapterState {
        public static final int $stable = 0;

        @NotNull
        public static final NotOnboardedDayOf INSTANCE = new NotOnboardedDayOf();

        private NotOnboardedDayOf() {
            super(null);
        }

        @Override // com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState
        @Nullable
        public Object buildAdapterItemsList(@NotNull ItineraryAdapter itineraryAdapter, @NotNull Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$NotOnboardedExistingPlansOnly;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState;", "<init>", "()V", "buildAdapterItemsList", "", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class NotOnboardedExistingPlansOnly extends ItineraryAdapterState {
        public static final int $stable = 0;

        @NotNull
        public static final NotOnboardedExistingPlansOnly INSTANCE = new NotOnboardedExistingPlansOnly();

        private NotOnboardedExistingPlansOnly() {
            super(null);
        }

        @Override // com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState
        @Nullable
        public Object buildAdapterItemsList(@NotNull ItineraryAdapter itineraryAdapter, @NotNull Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$NotOnboardedNoExistingPlans;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState;", "<init>", "()V", "buildAdapterItemsList", "", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class NotOnboardedNoExistingPlans extends ItineraryAdapterState {
        public static final int $stable = 0;

        @NotNull
        public static final NotOnboardedNoExistingPlans INSTANCE = new NotOnboardedNoExistingPlans();

        private NotOnboardedNoExistingPlans() {
            super(null);
        }

        @Override // com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState
        @Nullable
        public Object buildAdapterItemsList(@NotNull ItineraryAdapter itineraryAdapter, @NotNull Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$NotOnboardedPreArrival;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState;", "<init>", "()V", "buildAdapterItemsList", "", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class NotOnboardedPreArrival extends ItineraryAdapterState {
        public static final int $stable = 0;

        @NotNull
        public static final NotOnboardedPreArrival INSTANCE = new NotOnboardedPreArrival();

        private NotOnboardedPreArrival() {
            super(null);
        }

        @Override // com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState
        @Nullable
        public Object buildAdapterItemsList(@NotNull ItineraryAdapter itineraryAdapter, @NotNull Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$OnboardedDayOf;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState;", "<init>", "()V", "buildAdapterItemsList", "", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class OnboardedDayOf extends ItineraryAdapterState {
        public static final int $stable = 0;

        @NotNull
        public static final OnboardedDayOf INSTANCE = new OnboardedDayOf();

        private OnboardedDayOf() {
            super(null);
        }

        @Override // com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState
        @Nullable
        public Object buildAdapterItemsList(@NotNull ItineraryAdapter itineraryAdapter, @NotNull Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005H\u0097@¢\u0006\u0002\u0010\u0012J2\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u0002J0\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fH\u0002J$\u0010\u001d\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010\u00032\u0006\u0010 \u001a\u00020\u0016H\u0002J@\u0010!\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b0\"0\u000f2\u001e\u0010$\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b0\"0%H\u0002J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fH\u0002J\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fH\u0002J:\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020#H\u0002J2\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\u0006\u0010\u001e\u001a\u00020#H\u0002J\u0010\u00105\u001a\u0002062\u0006\u0010,\u001a\u00020\u0003H\u0002J.\u00107\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000f082\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fH\u0002J\u0016\u0010:\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020;0\u000bH\u0002J\u0010\u0010<\u001a\u00020=2\u0006\u0010\u001e\u001a\u00020#H\u0002J\u0010\u0010>\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020#H\u0002J\u0010\u0010?\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020#H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002000/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b1\u00102¨\u0006@"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$OnboardedPreArrival;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState;", "selectedParkId", "", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "gpReminderUiItemFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider;)V", "orderList", "", "compareParkIds", "Ljava/util/Comparator;", "getMustDosIds", "", "buildAdapterItemsList", "", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateExpansionSList1s", "Lcom/disney/wdpro/recommender/core/model/SList1;", "items", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "mustDosGroupTypeId", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData$GroupTypeID;", "sectionOverrideText", "updateMustDoAnalytics", "groupTypeID", "section", "updateSListSection", "groupType", "sectionText", ScanAndGoApiPathConstants.PATH_ITEM, "sortGroups", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData;", "sections", "", "sortSectionMustDos", "sectionMustDos", "sortRecommendations", "recommendations", "filterRecommendationsForMustDoSection", "allRecommendations", RecommenderServiceConstants.PARK_ID, "getLimitedRecommendations", "experienceCategories", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperienceCategoryData;", "getExperienceCategories", "()Ljava/util/Map;", "experienceCategories$delegate", "Lkotlin/Lazy;", "makeParkSeparator", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosParkSeparatorAdapter$ViewType;", "addExistingPlanItems", "Lkotlin/Pair;", "existingPlans", "insertExistingPlanHeaders", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getRemainingDays", "", "getGroupRemainingDaysTitle", "getGroupRemainingDaysSubtitle", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nItineraryAdapterState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryAdapterState.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$OnboardedPreArrival\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,696:1\n3301#2,10:697\n3301#2,10:707\n1869#2,2:717\n388#2,7:719\n1491#2:726\n1516#2,3:727\n1519#2,3:737\n1869#2,2:741\n1878#2,2:744\n3301#2,10:746\n3301#2,10:756\n1068#2:766\n1068#2:767\n1878#2,2:768\n774#2:770\n865#2,2:771\n774#2:773\n865#2,2:774\n774#2:776\n865#2,2:777\n1869#2,2:779\n1869#2,2:781\n1880#2:783\n1880#2:784\n1869#2,2:785\n1563#2:788\n1634#2,3:789\n295#2,2:792\n1761#2,3:794\n1878#2,2:797\n1878#2,3:799\n1880#2:802\n1869#2,2:803\n774#2:805\n865#2,2:806\n774#2:808\n865#2,2:809\n774#2:811\n865#2,2:812\n774#2:814\n865#2,2:815\n1878#2,3:817\n1869#2:820\n1869#2,2:821\n1870#2:823\n382#3,7:730\n216#4:740\n217#4:743\n1#5:787\n*S KotlinDebug\n*F\n+ 1 ItineraryAdapterState.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$OnboardedPreArrival\n*L\n142#1:697,10\n144#1:707,10\n155#1:717,2\n167#1:719,7\n182#1:726\n182#1:727,3\n182#1:737,3\n193#1:741,2\n208#1:744,2\n219#1:746,10\n224#1:756,10\n236#1:766\n239#1:767\n242#1:768,2\n250#1:770\n250#1:771,2\n256#1:773\n256#1:774,2\n261#1:776\n261#1:777,2\n283#1:779,2\n305#1:781,2\n242#1:783\n208#1:784\n340#1:785,2\n347#1:788\n347#1:789,3\n356#1:792,2\n369#1:794,3\n401#1:797,2\n408#1:799,3\n401#1:802\n433#1:803,2\n486#1:805\n486#1:806,2\n513#1:808\n513#1:809,2\n520#1:811\n520#1:812,2\n531#1:814\n531#1:815,2\n570#1:817,3\n543#1:820\n546#1:821,2\n543#1:823\n182#1:730,7\n188#1:740\n188#1:743\n*E\n"})
    public static final class OnboardedPreArrival extends ItineraryAdapterState {
        public static final int $stable = 8;

        @NotNull
        private final Comparator<String> compareParkIds;

        /* JADX INFO: renamed from: experienceCategories$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy experienceCategories;

        @NotNull
        private final RecommenderGpReminderUiItemFactoryProvider gpReminderUiItemFactory;

        @NotNull
        private final ItineraryAdapter itineraryAdapter;

        @NotNull
        private final List<String> orderList;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MustDosGroupTypeData.GroupTypeID.values().length];
                try {
                    iArr[MustDosGroupTypeData.GroupTypeID.TSR.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MustDosGroupTypeData.GroupTypeID.MO_QSR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MustDosGroupTypeData.GroupTypeID.ATTR_ENT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MustDosGroupTypeData.GroupTypeID.EEC.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnboardedPreArrival(@Nullable String str, @NotNull ItineraryAdapter itineraryAdapter, @NotNull RecommenderGpReminderUiItemFactoryProvider recommenderGpReminderUiItemFactoryProvider) {
            super(null);
            Intrinsics.checkNotNullParameter(itineraryAdapter, "itineraryAdapter");
            Intrinsics.checkNotNullParameter(recommenderGpReminderUiItemFactoryProvider, "gpReminderUiItemFactory");
            this.itineraryAdapter = itineraryAdapter;
            this.gpReminderUiItemFactory = recommenderGpReminderUiItemFactoryProvider;
            List<String> listMutableListOf = CollectionsKt.mutableListOf(new String[]{null, "80007823", "80007998", "80007838", "80007944", "336894", "330339"});
            this.orderList = listMutableListOf;
            String strEntityId = str != null ? StringUtils.entityId(str) : null;
            int iIndexOf = listMutableListOf.indexOf(strEntityId);
            if (iIndexOf >= 0) {
                listMutableListOf.remove(iIndexOf);
                listMutableListOf.add(strEntityId);
            }
            this.compareParkIds = new Comparator() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState$OnboardedPreArrival$special$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(this.this$0.orderList.indexOf((String) t2)), Integer.valueOf(this.this$0.orderList.indexOf((String) t)));
                }
            };
            this.experienceCategories = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.f
                public final Object invoke() {
                    return ItineraryAdapterState.OnboardedPreArrival.experienceCategories_delegate$lambda$0(this.a);
                }
            });
        }

        private final Pair<List<UIRecommenderItem>, List<String>> addExistingPlanItems(List<? extends UIRecommenderItem> existingPlans) {
            Facility facility;
            ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i = 1;
            int i2 = 1;
            int i3 = 0;
            String str = null;
            for (Object obj : existingPlans) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) obj;
                ItineraryItem itineraryItem = uIRecommenderItem.getItineraryItem();
                String locationId$recommender_lib_release = itineraryItem != null ? itineraryAdapter.getLocationId$recommender_lib_release(itineraryItem) : null;
                if (locationId$recommender_lib_release != null && !StringsKt.isBlank(locationId$recommender_lib_release) && !Intrinsics.areEqual(locationId$recommender_lib_release, str)) {
                    int size = existingPlans.size() - i;
                    int i5 = i;
                    for (int i6 = i4; i6 < size; i6++) {
                        ItineraryItem itineraryItem2 = existingPlans.get(i6).getItineraryItem();
                        if (!(itineraryItem2 != null ? Intrinsics.areEqual(itineraryItem2.getMultipleParks(), Boolean.TRUE) : false)) {
                            Intrinsics.checkNotNull(itineraryItem2);
                            if (!Intrinsics.areEqual(itineraryAdapter.getLocationId$recommender_lib_release(itineraryItem2), locationId$recommender_lib_release)) {
                                String locationId$recommender_lib_release2 = itineraryAdapter.getLocationId$recommender_lib_release(itineraryItem2);
                                if (!(locationId$recommender_lib_release2 == null || StringsKt.isBlank(locationId$recommender_lib_release2))) {
                                    break;
                                }
                            }
                        }
                        if (itineraryItem2.isExistingPlanItem()) {
                            i5++;
                        }
                    }
                    if (str != null) {
                        try {
                            ItineraryParkHeaderData itineraryParkHeader = itineraryAdapter.getRecommenderThemer().getItineraryParkHeader(locationId$recommender_lib_release);
                            String parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
                            if ((parkName == null || StringsKt.isBlank(parkName)) && ((facility = uIRecommenderItem.getFacility()) == null || (parkName = facility.getAncestorEntertainmentVenue()) == null)) {
                                Facility facility2 = uIRecommenderItem.getFacility();
                                parkName = facility2 != null ? facility2.getAncestorResort() : null;
                            }
                            String str2 = parkName;
                            Boolean hideParkPass = uIRecommenderItem.getHideParkPass();
                            Boolean bool = Boolean.TRUE;
                            if (!Intrinsics.areEqual(hideParkPass, bool) && !Intrinsics.areEqual(uIRecommenderItem.getHideLocationHeader(), bool)) {
                                if (!CollectionsKt.contains(arrayList, str2) && str2 != null) {
                                    arrayList.add(str2);
                                }
                                itineraryAdapter.getItems().add(new ItineraryParkHeaderAdapter.ItineraryParkHeaderAdapterViewType(locationId$recommender_lib_release, str2, i5, itineraryAdapter.getItineraryFragment().getDestinationCode(), uIRecommenderItem.getFacility(), itineraryAdapter.getOnboardingViewModel().getItineraryDate$recommender_lib_release(), uIRecommenderItem.getAnalyticsContext(), itineraryAdapter.getRecommenderThemer(), itineraryAdapter.getOnboardingViewModel(), itineraryAdapter.getAnalyticsUtils()));
                            }
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    }
                    str = locationId$recommender_lib_release;
                }
                if (!Intrinsics.areEqual(uIRecommenderItem.getHideParkPass(), Boolean.TRUE)) {
                    uIRecommenderItem.setCardAccessibilityLabel(itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.ItineraryExistingPlanAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("index", Integer.valueOf(i2)), TuplesKt.to("count", Integer.valueOf(existingPlans.size()))})));
                    itineraryAdapter.getItems().add(uIRecommenderItem);
                    arrayList2.add(uIRecommenderItem);
                    i2++;
                }
                i3 = i4;
                i = 1;
            }
            return new Pair<>(arrayList2, arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map experienceCategories_delegate$lambda$0(OnboardedPreArrival onboardedPreArrival) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<ExperienceCategoryData> experienceCategories = onboardedPreArrival.itineraryAdapter.getRecommenderThemer().getExperienceCategories();
            if (experienceCategories != null) {
                for (ExperienceCategoryData experienceCategoryData : experienceCategories) {
                    String entityType = experienceCategoryData.getEntityType();
                    if (entityType != null) {
                        String lowerCase = entityType.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        linkedHashMap.put(lowerCase, experienceCategoryData);
                    }
                    List entityTypes = experienceCategoryData.getEntityTypes();
                    if (entityTypes != null) {
                        Iterator it = entityTypes.iterator();
                        while (it.hasNext()) {
                            String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            linkedHashMap.put(lowerCase2, experienceCategoryData);
                        }
                    }
                }
            }
            return linkedHashMap;
        }

        private final List<UIRecommenderItem> filterRecommendationsForMustDoSection(List<? extends UIRecommenderItem> sectionMustDos, List<? extends UIRecommenderItem> allRecommendations, String parkId, MustDosGroupTypeData groupType) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : allRecommendations) {
                UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) obj;
                MustDosGroupTypeData mustDosGroupTypeData = RecommenderItineraryUtils.Companion.getMustDosGroupTypeData(uIRecommenderItem, this.itineraryAdapter.getRecommenderThemer());
                if ((mustDosGroupTypeData != null ? mustDosGroupTypeData.getId() : null) == groupType.getId()) {
                    ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
                    ItineraryItem itineraryItem = uIRecommenderItem.getItineraryItem();
                    Intrinsics.checkNotNull(itineraryItem);
                    if (Intrinsics.areEqual(itineraryAdapter.getLocationId$recommender_lib_release(itineraryItem), parkId)) {
                        arrayList.add(obj);
                    }
                }
            }
            return CollectionsKt.take(getLimitedRecommendations(sectionMustDos, arrayList, groupType), this.itineraryAdapter.getRecommenderThemer().getInt(MerlinIntType.ItineraryMaxRecommendationsNumber));
        }

        private final List<SList1> generateExpansionSList1s(List<? extends UIRecommenderItem> items, MustDosGroupTypeData.GroupTypeID mustDosGroupTypeId, String sectionOverrideText) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : items) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) obj;
                String str = mustDosGroupTypeId != null ? SList1.ItinerarySListType.CD.getValue() + ScanAndGoConstantsKt.BAR_CHARACTER + mustDosGroupTypeId : null;
                ArrayList arrayList2 = new ArrayList();
                List sListItems = uIRecommenderItem.getSListItems();
                if (sListItems != null) {
                    int i3 = 0;
                    for (Object obj2 : sListItems) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        SList1.Builder builder = (SList1.Builder) obj2;
                        builder.order(0);
                        builder.subOrder(Integer.valueOf(i2));
                        if (str != null) {
                            builder.itinerarySListTypes((List) null);
                            builder.type(str);
                        }
                        if (sectionOverrideText != null) {
                            builder.section(sectionOverrideText);
                        }
                        arrayList2.add(builder.build());
                        i3 = i4;
                    }
                }
                arrayList.addAll(arrayList2);
                i = i2;
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }

        private final Map<String, ExperienceCategoryData> getExperienceCategories() {
            return (Map) this.experienceCategories.getValue();
        }

        private final String getGroupRemainingDaysSubtitle(MustDosGroupTypeData groupType) {
            return getRemainingDays(groupType) == 0 ? groupType.getGroupTitleAvailable() : groupType.getGroupTitle();
        }

        private final String getGroupRemainingDaysTitle(MustDosGroupTypeData groupType) {
            ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
            int remainingDays = getRemainingDays(groupType);
            if (remainingDays < 1) {
                return itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.ItineraryAvailableNowHeaderText);
            }
            return remainingDays == 1 ? itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.ItineraryAvailableIn1DayText) : itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.ItineraryAvailableInDaysText, MapsKt.mapOf(TuplesKt.to("remainingDays", Integer.valueOf(remainingDays))));
        }

        private final List<UIRecommenderItem> getLimitedRecommendations(List<? extends UIRecommenderItem> sectionMustDos, List<? extends UIRecommenderItem> recommendations, MustDosGroupTypeData groupType) {
            int selectionLimit = this.itineraryAdapter.getRecommenderThemer().getInt(MerlinIntType.ItineraryDefaultRecommendationsSelectionLimit);
            MustDosGroupTypeData.GroupTypeID id = groupType.getId();
            int i = id == null ? -1 : WhenMappings.$EnumSwitchMapping$0[id.ordinal()];
            if (i != 3) {
                if (i != 4) {
                    return CollectionsKt.emptyList();
                }
                ExperienceCategoryData experienceCategoryData = getExperienceCategories().get("merchandisefacility");
                if (experienceCategoryData != null) {
                    selectionLimit = experienceCategoryData.getSelectionLimit();
                }
                int iNumberOf = RecommenderItineraryUtilsKt.numberOf(sectionMustDos, "merchandisefacility") + RecommenderItineraryUtilsKt.numberOf(sectionMustDos, "tour");
                ArrayList arrayList = new ArrayList();
                for (Object obj : recommendations) {
                    UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) obj;
                    if (RecommenderItineraryUtilsKt.isOfType(uIRecommenderItem, "merchandisefacility") || RecommenderItineraryUtilsKt.isOfType(uIRecommenderItem, "tour")) {
                        arrayList.add(obj);
                    }
                }
                return CollectionsKt.take(arrayList, Integer.max(selectionLimit - iNumberOf, 0));
            }
            ExperienceCategoryData experienceCategoryData2 = getExperienceCategories().get("attraction");
            int selectionLimit2 = experienceCategoryData2 != null ? experienceCategoryData2.getSelectionLimit() : selectionLimit;
            int iNumberOf2 = RecommenderItineraryUtilsKt.numberOf(sectionMustDos, "attraction");
            List<? extends UIRecommenderItem> list = recommendations;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (RecommenderItineraryUtilsKt.isOfType((UIRecommenderItem) obj2, "attraction")) {
                    arrayList2.add(obj2);
                }
            }
            List listTake = CollectionsKt.take(arrayList2, Integer.max(selectionLimit2 - iNumberOf2, 0));
            ExperienceCategoryData experienceCategoryData3 = getExperienceCategories().get("entertainment");
            if (experienceCategoryData3 != null) {
                selectionLimit = experienceCategoryData3.getSelectionLimit();
            }
            int iNumberOf3 = RecommenderItineraryUtilsKt.numberOf(sectionMustDos, "entertainment");
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (RecommenderItineraryUtilsKt.isOfType((UIRecommenderItem) obj3, "entertainment")) {
                    arrayList3.add(obj3);
                }
            }
            return CollectionsKt.plus(listTake, CollectionsKt.take(arrayList3, Integer.max(selectionLimit - iNumberOf3, 0)));
        }

        private final List<String> getMustDosIds(ItineraryAdapter itineraryAdapter) {
            List<String> selectedMustDosIds = itineraryAdapter.getOnboardingViewModel().getSelectedMustDosIds();
            return selectedMustDosIds == null ? CollectionsKt.emptyList() : selectedMustDosIds;
        }

        private final int getRemainingDays(MustDosGroupTypeData groupType) {
            ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
            MustDosGroupTypeData.GroupTypeID id = groupType.getId();
            int i = id == null ? -1 : WhenMappings.$EnumSwitchMapping$0[id.ordinal()];
            if (i == 1) {
                Integer dineDaysUntilBookingEligible = this.itineraryAdapter.getOnboardingViewModel().getDineDaysUntilBookingEligible();
                if (dineDaysUntilBookingEligible != null) {
                    return dineDaysUntilBookingEligible.intValue();
                }
                return 0;
            }
            if (i != 4) {
                return itineraryAdapter.getOnboardingViewModel().getDateTimeUtils().differenceBetweenDays(itineraryAdapter.getOnboardingViewModel().getDateTimeUtils().serverTodayStart(), itineraryAdapter.getOnboardingViewModel().getItineraryDateOrSelectedDate$recommender_lib_release());
            }
            Integer eecDaysUntilBookingEligible = this.itineraryAdapter.getOnboardingViewModel().getEecDaysUntilBookingEligible();
            if (eecDaysUntilBookingEligible != null) {
                return eecDaysUntilBookingEligible.intValue();
            }
            return 0;
        }

        private final void insertExistingPlanHeaders(List<MADiffUtilAdapterItem> items) {
            int i = 0;
            while (i < items.size()) {
                UIRecommenderItem uIRecommenderItem = (MADiffUtilAdapterItem) CollectionsKt.getOrNull(items, i - 1);
                UIRecommenderItem uIRecommenderItem2 = uIRecommenderItem instanceof UIRecommenderItem ? uIRecommenderItem : null;
                boolean z = uIRecommenderItem2 != null && uIRecommenderItem2.isExistingPlanItem();
                UIRecommenderItem uIRecommenderItem3 = items.get(i);
                UIRecommenderItem uIRecommenderItem4 = uIRecommenderItem3 instanceof UIRecommenderItem ? uIRecommenderItem3 : null;
                if (uIRecommenderItem4 != null && uIRecommenderItem4.isExistingPlanItem() && !z) {
                    items.add(i, new ItineraryExistingPlanHeaderAdapter.ItineraryExistingPlanHeaderAdapterViewType(0, 1, null));
                    i++;
                }
                i++;
            }
        }

        private final ItineraryMustDosParkSeparatorAdapter.ViewType makeParkSeparator(String parkId) {
            ItineraryParkHeaderData itineraryParkHeader = this.itineraryAdapter.getRecommenderThemer().getItineraryParkHeader(parkId);
            return new ItineraryMustDosParkSeparatorAdapter.ViewType(parkId, itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null);
        }

        private final List<Map.Entry<MustDosGroupTypeData, List<UIRecommenderItem>>> sortGroups(Set<? extends Map.Entry<MustDosGroupTypeData, List<UIRecommenderItem>>> sections) {
            return CollectionsKt.sortedWith(sections, ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.disney.wdpro.recommender.ui.itinerary.d
                public final Object invoke(Object obj) {
                    return ItineraryAdapterState.OnboardedPreArrival.sortGroups$lambda$0(this.a, (Map.Entry) obj);
                }
            }, new Function1() { // from class: com.disney.wdpro.recommender.ui.itinerary.e
                public final Object invoke(Object obj) {
                    return ItineraryAdapterState.OnboardedPreArrival.sortGroups$lambda$1((Map.Entry) obj);
                }
            }}));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable sortGroups$lambda$0(OnboardedPreArrival onboardedPreArrival, Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            return Integer.valueOf(onboardedPreArrival.getRemainingDays((MustDosGroupTypeData) entry.getKey()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable sortGroups$lambda$1(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            return Integer.valueOf(((MustDosGroupTypeData) entry.getKey()).getPriority());
        }

        private final List<UIRecommenderItem> sortRecommendations(List<? extends UIRecommenderItem> recommendations) {
            return CollectionsKt.sortedWith(recommendations, RecommenderItineraryUtils.Companion.sortUIRecommenderPreArrivalRecommendedItems());
        }

        private final List<UIRecommenderItem> sortSectionMustDos(List<? extends UIRecommenderItem> sectionMustDos) {
            return CollectionsKt.sortedWith(sectionMustDos, RecommenderItineraryUtils.Companion.sortUIRecommenderPreArrivalMustDos());
        }

        private final List<UIRecommenderItem> updateMustDoAnalytics(MustDosGroupTypeData.GroupTypeID groupTypeID, String section, List<? extends UIRecommenderItem> items) {
            ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                updateSListSection(groupTypeID, Intrinsics.areEqual(section, itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.ItineraryAvailableNowHeaderText)) ? section : itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.ItineraryAnalyticsCountdownSection), (UIRecommenderItem) it.next());
            }
            int i = itineraryAdapter.getRecommenderThemer().getInt(MerlinIntType.ItineraryMustDosCollapsedListMaxItems);
            return items.size() > i ? items.subList(0, i) : items;
        }

        private final void updateSListSection(MustDosGroupTypeData.GroupTypeID groupType, String sectionText, UIRecommenderItem item) {
            SList1.Builder builder;
            List sListItems = item.getSListItems();
            if (sListItems == null || sListItems.isEmpty()) {
                builder = null;
            } else {
                List sListItems2 = item.getSListItems();
                Intrinsics.checkNotNull(sListItems2);
                builder = (SList1.Builder) sListItems2.get(0);
            }
            if (builder != null) {
                if (groupType != null) {
                    builder.itinerarySListTypes((List) null);
                    builder.type(SList1.ItinerarySListType.CD.getValue() + ScanAndGoConstantsKt.BAR_CHARACTER + groupType);
                }
                builder.section(sectionText);
                item.setSListItems(CollectionsKt.mutableListOf(new SList1.Builder[]{builder}));
            }
        }

        /* JADX WARN: Code duplicated, block: B:103:0x0340  */
        /* JADX WARN: Code duplicated, block: B:108:0x036b  */
        /* JADX WARN: Code duplicated, block: B:112:0x0380  */
        /* JADX WARN: Code duplicated, block: B:114:0x0388  */
        /* JADX WARN: Code duplicated, block: B:118:0x03c5  */
        /* JADX WARN: Code duplicated, block: B:120:0x03dd  */
        /* JADX WARN: Code duplicated, block: B:122:0x03e5  */
        /* JADX WARN: Code duplicated, block: B:124:0x03f4  */
        /* JADX WARN: Code duplicated, block: B:126:0x03f7  */
        /* JADX WARN: Code duplicated, block: B:127:0x03fe  */
        /* JADX WARN: Code duplicated, block: B:130:0x0414  */
        /* JADX WARN: Code duplicated, block: B:132:0x0430  */
        /* JADX WARN: Code duplicated, block: B:133:0x0434  */
        /* JADX WARN: Code duplicated, block: B:137:0x046a  */
        /* JADX WARN: Code duplicated, block: B:140:0x0486  */
        /* JADX WARN: Code duplicated, block: B:142:0x049d  */
        /* JADX WARN: Code duplicated, block: B:143:0x04a1  */
        /* JADX WARN: Code duplicated, block: B:149:0x0513  */
        /* JADX WARN: Code duplicated, block: B:151:0x051b  */
        /* JADX WARN: Code duplicated, block: B:154:0x052c  */
        /* JADX WARN: Code duplicated, block: B:156:0x0533  */
        /* JADX WARN: Code duplicated, block: B:158:0x0542  */
        /* JADX WARN: Code duplicated, block: B:160:0x0545  */
        /* JADX WARN: Code duplicated, block: B:163:0x055a  */
        /* JADX WARN: Code duplicated, block: B:165:0x0574  */
        /* JADX WARN: Code duplicated, block: B:168:0x057f  */
        /* JADX WARN: Code duplicated, block: B:169:0x0584  */
        /* JADX WARN: Code duplicated, block: B:172:0x058e  */
        /* JADX WARN: Code duplicated, block: B:174:0x0591  */
        /* JADX WARN: Code duplicated, block: B:176:0x059c  */
        /* JADX WARN: Code duplicated, block: B:178:0x059f  */
        /* JADX WARN: Code duplicated, block: B:179:0x05a9  */
        /* JADX WARN: Code duplicated, block: B:182:0x05bc  */
        /* JADX WARN: Code duplicated, block: B:184:0x05d5  */
        /* JADX WARN: Code duplicated, block: B:185:0x05da  */
        /* JADX WARN: Code duplicated, block: B:188:0x05e1  */
        /* JADX WARN: Code duplicated, block: B:191:0x05f5  */
        /* JADX WARN: Code duplicated, block: B:194:0x060c  */
        /* JADX WARN: Code duplicated, block: B:196:0x0621  */
        /* JADX WARN: Code duplicated, block: B:197:0x0626  */
        /* JADX WARN: Code duplicated, block: B:200:0x062d  */
        /* JADX WARN: Code duplicated, block: B:209:0x0657  */
        /* JADX WARN: Code duplicated, block: B:211:0x066f  */
        /* JADX WARN: Code duplicated, block: B:215:0x0680 A[LOOP:10: B:213:0x067a->B:215:0x0680, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:218:0x069a  */
        /* JADX WARN: Code duplicated, block: B:219:0x06ad  */
        /* JADX WARN: Code duplicated, block: B:221:0x06eb  */
        /* JADX WARN: Code duplicated, block: B:224:0x06fa  */
        /* JADX WARN: Code duplicated, block: B:227:0x0706 A[LOOP:11: B:225:0x0700->B:227:0x0706, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:230:0x0723  */
        /* JADX WARN: Code duplicated, block: B:239:0x0760  */
        /* JADX WARN: Code duplicated, block: B:244:0x0792  */
        /* JADX WARN: Code duplicated, block: B:247:0x07b9 A[LOOP:14: B:245:0x07b3->B:247:0x07b9, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:252:0x07eb A[LOOP:15: B:250:0x07e5->B:252:0x07eb, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:255:0x080d  */
        /* JADX WARN: Code duplicated, block: B:258:0x081a  */
        /* JADX WARN: Code duplicated, block: B:260:0x0827  */
        /* JADX WARN: Code duplicated, block: B:261:0x082c  */
        /* JADX WARN: Code duplicated, block: B:280:0x0876  */
        /* JADX WARN: Code duplicated, block: B:286:0x0888  */
        /* JADX WARN: Code duplicated, block: B:289:0x0892  */
        /* JADX WARN: Code duplicated, block: B:291:0x089e  */
        /* JADX WARN: Code duplicated, block: B:292:0x08a3  */
        /* JADX WARN: Code duplicated, block: B:297:0x08ae  */
        /* JADX WARN: Code duplicated, block: B:298:0x08b3  */
        /* JADX WARN: Code duplicated, block: B:303:0x08be  */
        /* JADX WARN: Code duplicated, block: B:304:0x08c3  */
        /* JADX WARN: Code duplicated, block: B:309:0x08ce  */
        /* JADX WARN: Code duplicated, block: B:310:0x08d3  */
        /* JADX WARN: Code duplicated, block: B:316:0x08e9  */
        /* JADX WARN: Code duplicated, block: B:321:0x0251 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:327:0x029e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:347:0x076c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:350:0x0577 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:355:0x05e4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:358:0x0630 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:361:0x0856 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:371:0x08d8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:372:0x08a8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:373:0x08b8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:374:0x08c8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:375:0x08d6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:377:0x088c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:378:0x088c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:379:0x088c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:380:0x088c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:46:0x01ec  */
        /* JADX WARN: Code duplicated, block: B:49:0x0207  */
        /* JADX WARN: Code duplicated, block: B:51:0x0211  */
        /* JADX WARN: Code duplicated, block: B:52:0x0216  */
        /* JADX WARN: Code duplicated, block: B:54:0x021a  */
        /* JADX WARN: Code duplicated, block: B:55:0x0221  */
        /* JADX WARN: Code duplicated, block: B:74:0x0281  */
        /* JADX WARN: Code duplicated, block: B:76:0x0296  */
        /* JADX WARN: Code duplicated, block: B:7:0x0019  */
        /* JADX WARN: Code duplicated, block: B:81:0x02bd  */
        /* JADX WARN: Code duplicated, block: B:84:0x02d5  */
        /* JADX WARN: Code duplicated, block: B:87:0x02ec  */
        /* JADX WARN: Code duplicated, block: B:89:0x02fe  */
        /* JADX WARN: Code duplicated, block: B:91:0x0306  */
        /* JADX WARN: Code duplicated, block: B:92:0x030d  */
        /* JADX WARN: Code duplicated, block: B:97:0x0326  */
        @Override // com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState
        @SuppressLint({"NotifyDataSetChanged"})
        @Nullable
        public Object buildAdapterItemsList(@NotNull ItineraryAdapter itineraryAdapter, @NotNull Continuation<? super Unit> continuation) {
            ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1 itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1;
            ItineraryAdapter itineraryAdapter2;
            Object obj;
            int i;
            PreArrivalMustDoItemDecorator preArrivalMustDoItemDecorator;
            PreArrivalRecommendedItemDecorator preArrivalRecommendedItemDecorator;
            ItineraryAdapter itineraryAdapter3;
            List<? extends UIRecommenderItem> list;
            List list2;
            List<? extends UIRecommenderItem> list3;
            List<String> list4;
            ItineraryAdapter itineraryAdapter4;
            List<String> list5;
            List mutableList;
            LinkedHashMap linkedHashMap;
            LinkedHashMap linkedHashMap2;
            Iterator it;
            int i2;
            int selectionLimit;
            ExperienceCategoryData experienceCategoryData;
            Iterator it2;
            int i3;
            RecommenderGpPurchaseReminderSectionContent reminderCardContent$recommender_lib_release;
            ArrayList arrayList;
            Iterator<T> it3;
            List<? extends UIRecommenderItem> list6;
            Iterator<T> it4;
            Object next;
            UIRecommenderItem uIRecommenderItem;
            String ancestorThemeParkId;
            Iterator<T> it5;
            UIRecommenderItem uIRecommenderItem2;
            ItineraryItem itineraryItem;
            ItineraryItem.ItemType itemType;
            ItineraryItem itineraryItem2;
            ItineraryItem.ItemType itemType2;
            ItineraryItem itineraryItem3;
            ItineraryItem.ItemType itemType3;
            ItineraryItem itineraryItem4;
            ItineraryItem.ItemType itemType4;
            boolean z;
            boolean z2;
            ItineraryItem itineraryItem5;
            String experienceId;
            Facility facility;
            ItineraryItem itineraryItem6;
            String experienceId2;
            Iterator<T> it6;
            int i4;
            String str;
            List<Map.Entry<MustDosGroupTypeData, List<UIRecommenderItem>>> listSortGroups;
            List<? extends UIRecommenderItem> arrayList2;
            ArrayList arrayList3;
            ArrayList arrayList4;
            List<? extends UIRecommenderItem> list7;
            List<String> list8;
            List<Map.Entry<MustDosGroupTypeData, List<UIRecommenderItem>>> list9;
            List listTake;
            List listTake2;
            Iterator it7;
            int i5;
            int i6;
            Map.Entry entry;
            MustDosGroupTypeData mustDosGroupTypeData;
            MustDosGroupTypeData.GroupTypeID id;
            int i7;
            List list10;
            Iterator it8;
            List<? extends UIRecommenderItem> arrayList5;
            MustDosGroupTypeData.GroupTypeID id2;
            int i8;
            List<? extends UIRecommenderItem> list11;
            int i9;
            ArrayList arrayList6;
            Iterator it9;
            List<UIRecommenderItem> listTake3;
            Object next2;
            MustDosGroupTypeData mustDosGroupTypeData2;
            MustDosGroupTypeData.GroupTypeID id3;
            List<UIRecommenderItem> listSortSectionMustDos;
            List<UIRecommenderItem> listSortRecommendations;
            String str2;
            List<UIRecommenderItem> list12;
            Iterator<T> it10;
            ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType;
            String groupRemainingDaysTitle;
            String imageUrl;
            Iterator<T> it11;
            int i10;
            List<SList1> listGenerateExpansionSList1s;
            ArrayList arrayList7;
            Iterator it12;
            Object next3;
            MustDosGroupTypeData mustDosGroupTypeData3;
            MustDosGroupTypeData.GroupTypeID id4;
            Iterator it13;
            Object next4;
            List<UIRecommenderItem> value;
            MustDosGroupTypeData.GroupTypeID id5;
            int i11;
            int i12;
            List<Map.Entry<MustDosGroupTypeData, List<UIRecommenderItem>>> list13;
            int i13;
            ArrayList arrayList8;
            ArrayList arrayList9;
            Iterator it14;
            Object next5;
            ArrayList arrayList10;
            ArrayList arrayList11;
            String str3;
            List<UIRecommenderItem> list14;
            MustDosGroupTypeData mustDosGroupTypeData4;
            Map map;
            List list15;
            Map map2;
            List list16;
            Map map3;
            String locationId$recommender_lib_release;
            Object arrayList12;
            ListIterator<MADiffUtilAdapterItem> listIterator;
            int iNextIndex;
            UIRecommenderItem uIRecommenderItem3;
            boolean z3;
            UIRecommenderItem uIRecommenderItem4;
            String itemType5;
            ItineraryAdapter itineraryAdapter5 = itineraryAdapter;
            if (continuation instanceof ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1) {
                itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1 = (ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1) continuation;
                int i14 = itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.label;
                if ((i14 & Integer.MIN_VALUE) != 0) {
                    itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.label = i14 - Integer.MIN_VALUE;
                } else {
                    itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1 = new ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1(this, continuation);
                }
            } else {
                itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1 = new ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1(this, continuation);
            }
            Object obj2 = itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i15 = itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.label;
            int i16 = 1;
            if (i15 == 0) {
                ResultKt.throwOnFailure(obj2);
                itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$0 = itineraryAdapter5;
                itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$1 = itineraryAdapter5;
                itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.I$0 = 0;
                itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.label = 1;
                Object objTransformItineraryToItems$recommender_lib_release = itineraryAdapter5.transformItineraryToItems$recommender_lib_release(itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1);
                if (objTransformItineraryToItems$recommender_lib_release != coroutine_suspended) {
                    itineraryAdapter2 = itineraryAdapter5;
                    obj = objTransformItineraryToItems$recommender_lib_release;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i15 == 1) {
                int i17 = itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.I$0;
                itineraryAdapter2 = (ItineraryAdapter) itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$1;
                ItineraryAdapter itineraryAdapter6 = (ItineraryAdapter) itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$0;
                ResultKt.throwOnFailure(obj2);
                i = i17;
                itineraryAdapter5 = itineraryAdapter6;
                obj = obj2;
            } else {
                if (i15 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$12;
                list2 = (List) itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$10;
                list5 = (List) itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$8;
                list4 = (List) itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$7;
                list3 = (List) itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$6;
                preArrivalRecommendedItemDecorator = (PreArrivalRecommendedItemDecorator) itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$5;
                preArrivalMustDoItemDecorator = (PreArrivalMustDoItemDecorator) itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$4;
                itineraryAdapter4 = (ItineraryAdapter) itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$1;
                itineraryAdapter3 = (ItineraryAdapter) itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$0;
                ResultKt.throwOnFailure(obj2);
            }
            mutableList = CollectionsKt.toMutableList((Collection) obj2);
            if (!mutableList.isEmpty()) {
                ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType2 = new ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType(mutableList, itineraryAdapter4.getItineraryFragment());
                List<MADiffUtilAdapterItem> items = itineraryAdapter4.getItems();
                listIterator = items.listIterator(items.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    }
                    uIRecommenderItem3 = (MADiffUtilAdapterItem) listIterator.previous();
                    z3 = uIRecommenderItem3 instanceof UIRecommenderItem;
                    if (z3) {
                        uIRecommenderItem4 = uIRecommenderItem3;
                    } else {
                        uIRecommenderItem4 = null;
                    }
                    if (uIRecommenderItem4 != null) {
                        itemType5 = uIRecommenderItem4.getItemType();
                    } else {
                        itemType5 = null;
                    }
                    if (Intrinsics.areEqual(itemType5, ItineraryItem.ItemType.PP.getValue()) && !(uIRecommenderItem3 instanceof ItineraryErrorHeaderAdapter.ItineraryErrorHeaderAdapterViewType)) {
                        UIRecommenderItem uIRecommenderItem5 = z3 ? uIRecommenderItem3 : null;
                        if (Intrinsics.areEqual(uIRecommenderItem5 != null ? uIRecommenderItem5.getItemType() : null, ItineraryItem.ItemType.RESORT.getValue())) {
                        }
                    }
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
                itineraryAdapter4.getItems().add(Math.max(iNextIndex + 1, 0), itineraryRecommendationsContainerAdapterViewType2);
                list3.addAll(itineraryRecommendationsContainerAdapterViewType2.getRecommendations());
            }
            insertExistingPlanHeaders(itineraryAdapter4.getItems());
            linkedHashMap = new LinkedHashMap();
            for (Object obj3 : list2) {
                locationId$recommender_lib_release = itineraryAdapter4.getLocationId$recommender_lib_release(((UIRecommenderItem) obj3).getItineraryItem());
                arrayList12 = linkedHashMap.get(locationId$recommender_lib_release);
                if (arrayList12 == null) {
                    arrayList12 = new ArrayList();
                    linkedHashMap.put(locationId$recommender_lib_release, arrayList12);
                }
                ((List) arrayList12).add(obj3);
            }
            SortedMap sortedMap = MapsKt.toSortedMap(linkedHashMap, this.compareParkIds);
            linkedHashMap2 = new LinkedHashMap();
            it = sortedMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                str3 = (String) entry2.getKey();
                list14 = (List) entry2.getValue();
                if (str3 != null) {
                    linkedHashMap2.put(str3, new LinkedHashMap());
                    Intrinsics.checkNotNull(list14);
                    for (UIRecommenderItem uIRecommenderItem6 : list14) {
                        mustDosGroupTypeData4 = RecommenderItineraryUtils.Companion.getMustDosGroupTypeData(uIRecommenderItem6, itineraryAdapter4.getRecommenderThemer());
                        if (mustDosGroupTypeData4 != null) {
                            map = (Map) linkedHashMap2.get(str3);
                            if (map != null) {
                                list15 = (List) map.get(mustDosGroupTypeData4);
                            } else {
                                list15 = null;
                            }
                            if (list15 != null && (map3 = (Map) linkedHashMap2.get(str3)) != null) {
                            }
                            map2 = (Map) linkedHashMap2.get(str3);
                            if (map2 == null && (list16 = (List) map2.get(mustDosGroupTypeData4)) != null) {
                                Boxing.boxBoolean(list16.add(uIRecommenderItem6));
                            }
                        } else {
                            it = it;
                        }
                        it = it;
                    }
                }
                it = it;
            }
            i2 = itineraryAdapter3.getRecommenderThemer().getInt(MerlinIntType.ItineraryMaxRecommendationsNumber);
            selectionLimit = itineraryAdapter4.getRecommenderThemer().getInt(MerlinIntType.ItineraryDefaultRecommendationsSelectionLimit);
            experienceCategoryData = getExperienceCategories().get("restaurant");
            if (experienceCategoryData != null) {
                selectionLimit = experienceCategoryData.getSelectionLimit();
            }
            it2 = linkedHashMap2.entrySet().iterator();
            i3 = 0;
            while (it2.hasNext()) {
                Object next6 = it2.next();
                i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Map.Entry entry3 = (Map.Entry) next6;
                str = (String) entry3.getKey();
                listSortGroups = sortGroups(((Map) entry3.getValue()).entrySet());
                arrayList2 = new ArrayList<>();
                ArrayList arrayList13 = new ArrayList();
                ItineraryAdapter itineraryAdapter7 = itineraryAdapter3;
                arrayList3 = new ArrayList();
                Iterator it15 = it2;
                arrayList4 = new ArrayList();
                list7 = arrayList13;
                for (Map.Entry<MustDosGroupTypeData, List<UIRecommenderItem>> entry4 : listSortGroups) {
                    MustDosGroupTypeData key = entry4.getKey();
                    value = entry4.getValue();
                    id5 = key.getId();
                    if (id5 == null) {
                        i11 = -1;
                    } else {
                        i11 = WhenMappings.$EnumSwitchMapping$0[id5.ordinal()];
                    }
                    int i18 = selectionLimit;
                    if (i11 != i16) {
                        i12 = i3;
                        list13 = listSortGroups;
                        i13 = i4;
                        arrayList8 = new ArrayList();
                        arrayList9 = new ArrayList();
                        it14 = value.iterator();
                        while (it14.hasNext()) {
                            next5 = it14.next();
                            Iterator it16 = it14;
                            if (CollectionsKt.contains(list5, ((UIRecommenderItem) next5).getFacilityId())) {
                                arrayList8.add(next5);
                            } else {
                                arrayList9.add(next5);
                            }
                            it14 = it16;
                        }
                        Pair pair = new Pair(arrayList8, arrayList9);
                        arrayList2 = (List) pair.component1();
                        CollectionsKt.addAll(arrayList3, (List) pair.component2());
                    } else if (i11 != 2) {
                        i12 = i3;
                        list13 = listSortGroups;
                        i13 = i4;
                    } else {
                        arrayList10 = new ArrayList();
                        arrayList11 = new ArrayList();
                        for (Object obj4 : value) {
                            int i19 = i3;
                            List<Map.Entry<MustDosGroupTypeData, List<UIRecommenderItem>>> list17 = listSortGroups;
                            int i20 = i4;
                            if (CollectionsKt.contains(list5, ((UIRecommenderItem) obj4).getFacilityId())) {
                                arrayList10.add(obj4);
                            } else {
                                arrayList11.add(obj4);
                            }
                            i3 = i19;
                            listSortGroups = list17;
                            i4 = i20;
                        }
                        i12 = i3;
                        list13 = listSortGroups;
                        i13 = i4;
                        Pair pair2 = new Pair(arrayList10, arrayList11);
                        List<? extends UIRecommenderItem> list18 = (List) pair2.component1();
                        CollectionsKt.addAll(arrayList4, (List) pair2.component2());
                        list7 = list18;
                    }
                    list5 = list5;
                    selectionLimit = i18;
                    i3 = i12;
                    listSortGroups = list13;
                    i4 = i13;
                    i16 = 1;
                }
                list8 = list5;
                int i21 = selectionLimit;
                int i22 = i3;
                list9 = listSortGroups;
                int i23 = i4;
                int size = i21 - (arrayList2.size() + list7.size());
                listTake = CollectionsKt.take(CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$lambda$0$7$$inlined$sortedByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        ItineraryItem itineraryItem7 = ((UIRecommenderItem) t2).getItineraryItem();
                        Double score = itineraryItem7 != null ? itineraryItem7.getScore() : null;
                        ItineraryItem itineraryItem8 = ((UIRecommenderItem) t).getItineraryItem();
                        return ComparisonsKt.compareValues(score, itineraryItem8 != null ? itineraryItem8.getScore() : null);
                    }
                }), Integer.max(size, 0));
                listTake2 = CollectionsKt.take(CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$lambda$0$7$$inlined$sortedByDescending$2
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        ItineraryItem itineraryItem7 = ((UIRecommenderItem) t2).getItineraryItem();
                        Double score = itineraryItem7 != null ? itineraryItem7.getScore() : null;
                        ItineraryItem itineraryItem8 = ((UIRecommenderItem) t).getItineraryItem();
                        return ComparisonsKt.compareValues(score, itineraryItem8 != null ? itineraryItem8.getScore() : null);
                    }
                }), Integer.max(size, 0));
                it7 = list9.iterator();
                i5 = 0;
                while (it7.hasNext()) {
                    Object next7 = it7.next();
                    i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    entry = (Map.Entry) next7;
                    mustDosGroupTypeData = (MustDosGroupTypeData) entry.getKey();
                    id = mustDosGroupTypeData.getId();
                    if (id == null) {
                        i7 = -1;
                    } else {
                        i7 = WhenMappings.$EnumSwitchMapping$0[id.ordinal()];
                    }
                    list10 = listTake2;
                    if (i7 != 1) {
                        it8 = it7;
                        arrayList5 = arrayList2;
                    } else if (i7 != 2) {
                        Iterable iterable = (Iterable) entry.getValue();
                        arrayList5 = new ArrayList<>();
                        it13 = iterable.iterator();
                        while (it13.hasNext()) {
                            next4 = it13.next();
                            Iterator it17 = it13;
                            Iterator it18 = it7;
                            if (CollectionsKt.contains(list8, ((UIRecommenderItem) next4).getFacilityId())) {
                                arrayList5.add(next4);
                            }
                            it13 = it17;
                            it7 = it18;
                        }
                        it8 = it7;
                    } else {
                        it8 = it7;
                        arrayList5 = list7;
                    }
                    id2 = mustDosGroupTypeData.getId();
                    if (id2 == null) {
                        i8 = -1;
                    } else {
                        i8 = WhenMappings.$EnumSwitchMapping$0[id2.ordinal()];
                    }
                    if (i8 != 1) {
                        list11 = list;
                        i9 = i6;
                        arrayList6 = new ArrayList();
                        it9 = listTake.iterator();
                        while (it9.hasNext()) {
                            next2 = it9.next();
                            Iterator it19 = it9;
                            mustDosGroupTypeData2 = RecommenderItineraryUtils.Companion.getMustDosGroupTypeData((UIRecommenderItem) next2, itineraryAdapter4.getRecommenderThemer());
                            if (mustDosGroupTypeData2 != null) {
                                id3 = mustDosGroupTypeData2.getId();
                            } else {
                                id3 = null;
                            }
                            if (id3 == mustDosGroupTypeData.getId()) {
                                arrayList6.add(next2);
                            }
                            it9 = it19;
                        }
                        listTake3 = CollectionsKt.take(arrayList6, i2);
                    } else if (i8 != 2) {
                        listTake3 = filterRecommendationsForMustDoSection(arrayList5, list, str, mustDosGroupTypeData);
                        list11 = list;
                        i9 = i6;
                    } else {
                        arrayList7 = new ArrayList();
                        it12 = list10.iterator();
                        while (it12.hasNext()) {
                            next3 = it12.next();
                            List<? extends UIRecommenderItem> list19 = list;
                            Iterator it20 = it12;
                            int i24 = i6;
                            mustDosGroupTypeData3 = RecommenderItineraryUtils.Companion.getMustDosGroupTypeData((UIRecommenderItem) next3, itineraryAdapter4.getRecommenderThemer());
                            if (mustDosGroupTypeData3 != null) {
                                id4 = mustDosGroupTypeData3.getId();
                            } else {
                                id4 = null;
                            }
                            if (id4 == mustDosGroupTypeData.getId()) {
                                arrayList7.add(next3);
                            }
                            it12 = it20;
                            list = list19;
                            i6 = i24;
                        }
                        list11 = list;
                        i9 = i6;
                        listTake3 = CollectionsKt.take(arrayList7, i2);
                    }
                    listSortSectionMustDos = sortSectionMustDos(arrayList5);
                    listSortRecommendations = sortRecommendations(listTake3);
                    if (i5 == 0 && i22 > 0) {
                        itineraryAdapter4.getItems().add(makeParkSeparator(str));
                    }
                    if (listSortSectionMustDos.isEmpty()) {
                        str2 = str;
                    } else {
                        groupRemainingDaysTitle = getGroupRemainingDaysTitle(mustDosGroupTypeData);
                        imageUrl = RecommenderImageUtils.Companion.getImageUrl(mustDosGroupTypeData.getGroupIcon(), itineraryAdapter4.getContext());
                        if (imageUrl == null) {
                            imageUrl = "";
                        }
                        String str4 = imageUrl;
                        it11 = listSortSectionMustDos.iterator();
                        while (it11.hasNext()) {
                            preArrivalMustDoItemDecorator.decorate((UIRecommenderItem) it11.next());
                        }
                        i10 = itineraryAdapter4.getRecommenderThemer().getInt(MerlinIntType.ItineraryMustDosCollapsedListMaxItems);
                        if (listSortSectionMustDos.size() > i10) {
                            listGenerateExpansionSList1s = generateExpansionSList1s(listSortSectionMustDos.subList(i10, listSortSectionMustDos.size()), mustDosGroupTypeData.getId(), groupRemainingDaysTitle);
                        } else {
                            listGenerateExpansionSList1s = null;
                        }
                        str2 = str;
                        itineraryAdapter4.getItems().add(new ItineraryMustDosContainerAdapter.ViewType(mustDosGroupTypeData, listSortSectionMustDos, groupRemainingDaysTitle, getGroupRemainingDaysSubtitle(mustDosGroupTypeData), str4, mustDosGroupTypeData.getTopPicksTitle(), mustDosGroupTypeData.getTopPicksIcon(), mustDosGroupTypeData.getAllTopPicksTitle(), mustDosGroupTypeData.getId(), str2, listGenerateExpansionSList1s));
                        list3.addAll(updateMustDoAnalytics(mustDosGroupTypeData.getId(), getGroupRemainingDaysTitle(mustDosGroupTypeData), listSortSectionMustDos));
                    }
                    list12 = listSortRecommendations;
                    if (!list12.isEmpty()) {
                        it10 = listSortRecommendations.iterator();
                        while (it10.hasNext()) {
                            preArrivalRecommendedItemDecorator.decorate((UIRecommenderItem) it10.next());
                        }
                        itineraryRecommendationsContainerAdapterViewType = new ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType(CollectionsKt.toMutableList(list12), itineraryAdapter4.getItineraryFragment());
                        if (arrayList5.isEmpty()) {
                            itineraryRecommendationsContainerAdapterViewType.setTitle(getGroupRemainingDaysTitle(mustDosGroupTypeData));
                            itineraryRecommendationsContainerAdapterViewType.setSubtitle(getGroupRemainingDaysSubtitle(mustDosGroupTypeData));
                        }
                        itineraryAdapter4.getItems().add(itineraryRecommendationsContainerAdapterViewType);
                        list3.addAll(list12);
                    }
                    if (listTake3.isEmpty() && !arrayList5.isEmpty()) {
                        itineraryAdapter4.getItems().add(itineraryAdapter4.buildDisclaimerFooterItem(listSortSectionMustDos));
                    }
                    if (i5 < list9.size() - 1) {
                        itineraryAdapter4.getItems().add(new DividerHorizontalLineAdapter.ViewType());
                    }
                    str = str2;
                    listTake = listTake;
                    listTake2 = list10;
                    it7 = it8;
                    list = list11;
                    i5 = i9;
                    i2 = i2;
                }
                itineraryAdapter3 = itineraryAdapter7;
                it2 = it15;
                list5 = list8;
                selectionLimit = i21;
                i3 = i23;
                i16 = 1;
            }
            ItineraryAdapter itineraryAdapter8 = itineraryAdapter3;
            reminderCardContent$recommender_lib_release = itineraryAdapter8.getReminderCardContent();
            if (reminderCardContent$recommender_lib_release != null) {
                it6 = this.gpReminderUiItemFactory.provide(reminderCardContent$recommender_lib_release, new RecommenderGpReminderUiItemFactoryProvider.ReminderCardTrackingInfo(itineraryAdapter4.getReminderCardTrackingContent(), itineraryAdapter4.determineOrderForCurrentItem(itineraryAdapter4.getItems()))).create().iterator();
                while (it6.hasNext()) {
                    itineraryAdapter4.getItems().add((MADiffUtilAdapterItem) it6.next());
                }
                Unit unit = Unit.INSTANCE;
            }
            itineraryAdapter4.getPremierBanner$recommender_lib_release(itineraryAdapter8.getPremierPassBanners$recommender_lib_release());
            List<UIRecommenderItem> listMapBundleBanners$recommender_lib_release = itineraryAdapter4.mapBundleBanners$recommender_lib_release();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMapBundleBanners$recommender_lib_release, 10));
            it3 = listMapBundleBanners$recommender_lib_release.iterator();
            while (it3.hasNext()) {
                arrayList.add(new RecommenderLLBundleBannerAdapter.ViewType((UIRecommenderItem) it3.next()));
            }
            itineraryAdapter4.getItems().addAll(arrayList);
            itineraryAdapter4.orderBundleBanners$recommender_lib_release();
            itineraryAdapter4.addFooters$recommender_lib_release();
            if (itineraryAdapter4.getCurrentItinerary() != null) {
                list6 = list3;
                it4 = list6.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                    UIRecommenderItem uIRecommenderItem7 = (UIRecommenderItem) next;
                    itineraryItem6 = uIRecommenderItem7.getItineraryItem();
                    if (itineraryItem6 != null) {
                        experienceId2 = itineraryItem6.getExperienceId();
                    } else {
                        experienceId2 = null;
                    }
                    if (experienceId2 == null && uIRecommenderItem7.getItineraryItem().getItemType() != ItineraryItem.ItemType.PP && uIRecommenderItem7.getItineraryItem().getItemType() != ItineraryItem.ItemType.RESORT && itineraryAdapter4.getAppliesForHeaderUseCase().invoke(uIRecommenderItem7.getItineraryItem())) {
                        break;
                    }
                }
                uIRecommenderItem = (UIRecommenderItem) next;
                if (uIRecommenderItem != null || (itineraryItem5 = uIRecommenderItem.getItineraryItem()) == null || (experienceId = itineraryItem5.getExperienceId()) == null || (facility = itineraryAdapter4.getFacilityManager().getFacility(experienceId)) == null) {
                    ancestorThemeParkId = null;
                } else {
                    ancestorThemeParkId = facility.getAncestorThemeParkId();
                }
                itineraryAdapter4.setSelectedParkHeaderId$recommender_lib_release(ancestorThemeParkId);
                if ((list6 instanceof Collection) || !list6.isEmpty()) {
                    it5 = list6.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            uIRecommenderItem2 = (UIRecommenderItem) it5.next();
                            itineraryItem = uIRecommenderItem2.getItineraryItem();
                            if (itineraryItem != null) {
                                itemType = itineraryItem.getItemType();
                            } else {
                                itemType = null;
                            }
                            if (itemType != ItineraryItem.ItemType.PP) {
                                itineraryItem2 = uIRecommenderItem2.getItineraryItem();
                                if (itineraryItem2 != null) {
                                    itemType2 = itineraryItem2.getItemType();
                                } else {
                                    itemType2 = null;
                                }
                                if (itemType2 != ItineraryItem.ItemType.RESORT) {
                                    continue;
                                } else {
                                    itineraryItem3 = uIRecommenderItem2.getItineraryItem();
                                    if (itineraryItem3 != null) {
                                        itemType3 = itineraryItem3.getItemType();
                                    } else {
                                        itemType3 = null;
                                    }
                                    if (itemType3 != ItineraryItem.ItemType.RA) {
                                        continue;
                                    } else {
                                        itineraryItem4 = uIRecommenderItem2.getItineraryItem();
                                        if (itineraryItem4 != null) {
                                            itemType4 = itineraryItem4.getItemType();
                                        } else {
                                            itemType4 = null;
                                        }
                                        if (itemType4 != null) {
                                            z = true;
                                        }
                                    }
                                }
                            }
                        } else {
                            z = true;
                            if (Intrinsics.areEqual(itineraryAdapter4.getHasOnboarded(), Boxing.boxBoolean(true))) {
                                z2 = false;
                            }
                        }
                        z2 = z;
                    }
                } else {
                    z = true;
                    if (Intrinsics.areEqual(itineraryAdapter4.getHasOnboarded(), Boxing.boxBoolean(true))) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                }
                itineraryAdapter4.getItems().add(0, new ItinerarySummaryParkAdapter.ItinerarySummaryParkAdapterViewType(itineraryAdapter4.getHasOnboarded(), itineraryAdapter4.getSelectedParkHeaderId(), itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getItineraryDate(), Boxing.boxBoolean(itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getItineraryErrored()), itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getHideParkSummaryImage(), itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getEditSelectionsParkId(), Boxing.boxBoolean(z2)));
                Unit unit2 = Unit.INSTANCE;
            }
            itineraryAdapter4.trackItineraryLoad$recommender_lib_release(list3, itineraryAdapter4.getCurrentItinerary(), itineraryAdapter4.collectUserAlertsForAnalytics$recommender_lib_release(), list4);
            itineraryAdapter4.sendUserAlertAnalytics$recommender_lib_release();
            itineraryAdapter4.notifyAllChanged$recommender_lib_release();
            return Unit.INSTANCE;
            List list20 = (List) obj;
            PreArrivalExistingItemDecorator preArrivalExistingItemDecorator = new PreArrivalExistingItemDecorator(itineraryAdapter5);
            preArrivalMustDoItemDecorator = new PreArrivalMustDoItemDecorator(itineraryAdapter5);
            preArrivalRecommendedItemDecorator = new PreArrivalRecommendedItemDecorator(itineraryAdapter5);
            ArrayList arrayList14 = new ArrayList();
            ArrayList arrayList15 = new ArrayList();
            List<String> mustDosIds = getMustDosIds(itineraryAdapter5);
            ArrayList arrayList16 = new ArrayList();
            ArrayList arrayList17 = new ArrayList();
            for (Object obj5 : list20) {
                if (((UIRecommenderItem) obj5).isExistingPlanItem()) {
                    arrayList16.add(obj5);
                } else {
                    arrayList17.add(obj5);
                }
            }
            Pair pair3 = new Pair(arrayList16, arrayList17);
            List<? extends UIRecommenderItem> list21 = (List) pair3.component1();
            List list22 = (List) pair3.component2();
            ArrayList arrayList18 = new ArrayList();
            ArrayList arrayList19 = new ArrayList();
            for (Object obj6 : list22) {
                Object obj7 = coroutine_suspended;
                int i25 = i;
                List list23 = list22;
                if (CollectionsKt.contains(mustDosIds, ((UIRecommenderItem) obj6).getFacilityId())) {
                    arrayList18.add(obj6);
                } else {
                    arrayList19.add(obj6);
                }
                i = i25;
                coroutine_suspended = obj7;
                list22 = list23;
            }
            int i26 = i;
            Object obj8 = coroutine_suspended;
            List list24 = list22;
            Pair pair4 = new Pair(arrayList18, arrayList19);
            List list25 = (List) pair4.component1();
            List<? extends UIRecommenderItem> list26 = (List) pair4.component2();
            itineraryAdapter2.getItems().clear();
            itineraryAdapter2.addAlertHeaders$recommender_lib_release();
            Collections.sort(list21, RecommenderItineraryUtils.Companion.sortUIRecommenderItems());
            Iterator<T> it21 = list21.iterator();
            while (it21.hasNext()) {
                preArrivalExistingItemDecorator.decorate((UIRecommenderItem) it21.next());
            }
            Pair<List<UIRecommenderItem>, List<String>> pairAddExistingPlanItems = addExistingPlanItems(list21);
            arrayList14.addAll((Collection) pairAddExistingPlanItems.getFirst());
            arrayList15.addAll((Collection) pairAddExistingPlanItems.getSecond());
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$0 = itineraryAdapter5;
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$1 = itineraryAdapter2;
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$2 = SpillingKt.nullOutSpilledVariable(list20);
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$3 = SpillingKt.nullOutSpilledVariable(preArrivalExistingItemDecorator);
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$4 = preArrivalMustDoItemDecorator;
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$5 = preArrivalRecommendedItemDecorator;
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$6 = arrayList14;
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$7 = arrayList15;
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$8 = mustDosIds;
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$9 = SpillingKt.nullOutSpilledVariable(list21);
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$10 = list24;
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$11 = SpillingKt.nullOutSpilledVariable(list25);
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.L$12 = list26;
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.I$0 = i26;
            itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1.label = 2;
            Object recommendedActivities$recommender_lib_release = itineraryAdapter2.getRecommendedActivities$recommender_lib_release(itineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$1);
            coroutine_suspended = obj8;
            if (recommendedActivities$recommender_lib_release != coroutine_suspended) {
                itineraryAdapter3 = itineraryAdapter5;
                list = list26;
                obj2 = recommendedActivities$recommender_lib_release;
                list2 = list24;
                list3 = arrayList14;
                list4 = arrayList15;
                itineraryAdapter4 = itineraryAdapter2;
                list5 = mustDosIds;
                mutableList = CollectionsKt.toMutableList((Collection) obj2);
                if (!mutableList.isEmpty()) {
                    ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType3 = new ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType(mutableList, itineraryAdapter4.getItineraryFragment());
                    List<MADiffUtilAdapterItem> items2 = itineraryAdapter4.getItems();
                    listIterator = items2.listIterator(items2.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            iNextIndex = -1;
                            break;
                        }
                        uIRecommenderItem3 = (MADiffUtilAdapterItem) listIterator.previous();
                        z3 = uIRecommenderItem3 instanceof UIRecommenderItem;
                        if (z3) {
                            uIRecommenderItem4 = uIRecommenderItem3;
                        } else {
                            uIRecommenderItem4 = null;
                        }
                        if (uIRecommenderItem4 != null) {
                            itemType5 = uIRecommenderItem4.getItemType();
                        } else {
                            itemType5 = null;
                        }
                        if (Intrinsics.areEqual(itemType5, ItineraryItem.ItemType.PP.getValue())) {
                        }
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                    itineraryAdapter4.getItems().add(Math.max(iNextIndex + 1, 0), itineraryRecommendationsContainerAdapterViewType3);
                    list3.addAll(itineraryRecommendationsContainerAdapterViewType3.getRecommendations());
                }
                insertExistingPlanHeaders(itineraryAdapter4.getItems());
                linkedHashMap = new LinkedHashMap();
                while (r4.hasNext()) {
                    locationId$recommender_lib_release = itineraryAdapter4.getLocationId$recommender_lib_release(((UIRecommenderItem) obj3).getItineraryItem());
                    arrayList12 = linkedHashMap.get(locationId$recommender_lib_release);
                    if (arrayList12 == null) {
                        arrayList12 = new ArrayList();
                        linkedHashMap.put(locationId$recommender_lib_release, arrayList12);
                    }
                    ((List) arrayList12).add(obj3);
                }
                SortedMap sortedMap2 = MapsKt.toSortedMap(linkedHashMap, this.compareParkIds);
                linkedHashMap2 = new LinkedHashMap();
                it = sortedMap2.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry5 = (Map.Entry) it.next();
                    str3 = (String) entry5.getKey();
                    list14 = (List) entry5.getValue();
                    if (str3 != null) {
                        linkedHashMap2.put(str3, new LinkedHashMap());
                        Intrinsics.checkNotNull(list14);
                        while (r6.hasNext()) {
                            mustDosGroupTypeData4 = RecommenderItineraryUtils.Companion.getMustDosGroupTypeData(uIRecommenderItem6, itineraryAdapter4.getRecommenderThemer());
                            if (mustDosGroupTypeData4 != null) {
                                map = (Map) linkedHashMap2.get(str3);
                                if (map != null) {
                                    list15 = (List) map.get(mustDosGroupTypeData4);
                                } else {
                                    list15 = null;
                                }
                                if (list15 != null) {
                                }
                                map2 = (Map) linkedHashMap2.get(str3);
                                if (map2 == null) {
                                }
                            } else {
                                it = it;
                            }
                            it = it;
                        }
                    }
                    it = it;
                }
                i2 = itineraryAdapter3.getRecommenderThemer().getInt(MerlinIntType.ItineraryMaxRecommendationsNumber);
                selectionLimit = itineraryAdapter4.getRecommenderThemer().getInt(MerlinIntType.ItineraryDefaultRecommendationsSelectionLimit);
                experienceCategoryData = getExperienceCategories().get("restaurant");
                if (experienceCategoryData != null) {
                    selectionLimit = experienceCategoryData.getSelectionLimit();
                }
                it2 = linkedHashMap2.entrySet().iterator();
                i3 = 0;
                while (it2.hasNext()) {
                    Object next8 = it2.next();
                    i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Map.Entry entry6 = (Map.Entry) next8;
                    str = (String) entry6.getKey();
                    listSortGroups = sortGroups(((Map) entry6.getValue()).entrySet());
                    arrayList2 = new ArrayList<>();
                    ArrayList arrayList110 = new ArrayList();
                    ItineraryAdapter itineraryAdapter9 = itineraryAdapter3;
                    arrayList3 = new ArrayList();
                    Iterator it110 = it2;
                    arrayList4 = new ArrayList();
                    list7 = arrayList110;
                    while (r20.hasNext()) {
                        MustDosGroupTypeData key2 = entry4.getKey();
                        value = entry4.getValue();
                        id5 = key2.getId();
                        if (id5 == null) {
                            i11 = -1;
                        } else {
                            i11 = WhenMappings.$EnumSwitchMapping$0[id5.ordinal()];
                        }
                        int i110 = selectionLimit;
                        if (i11 != i16) {
                            i12 = i3;
                            list13 = listSortGroups;
                            i13 = i4;
                            arrayList8 = new ArrayList();
                            arrayList9 = new ArrayList();
                            it14 = value.iterator();
                            while (it14.hasNext()) {
                                next5 = it14.next();
                                Iterator it111 = it14;
                                if (CollectionsKt.contains(list5, ((UIRecommenderItem) next5).getFacilityId())) {
                                    arrayList8.add(next5);
                                } else {
                                    arrayList9.add(next5);
                                }
                                it14 = it111;
                            }
                            Pair pair5 = new Pair(arrayList8, arrayList9);
                            arrayList2 = (List) pair5.component1();
                            CollectionsKt.addAll(arrayList3, (List) pair5.component2());
                        } else if (i11 != 2) {
                            i12 = i3;
                            list13 = listSortGroups;
                            i13 = i4;
                        } else {
                            arrayList10 = new ArrayList();
                            arrayList11 = new ArrayList();
                            while (r19.hasNext()) {
                                int i111 = i3;
                                List<Map.Entry<MustDosGroupTypeData, List<UIRecommenderItem>>> list110 = listSortGroups;
                                int i27 = i4;
                                if (CollectionsKt.contains(list5, ((UIRecommenderItem) obj4).getFacilityId())) {
                                    arrayList10.add(obj4);
                                } else {
                                    arrayList11.add(obj4);
                                }
                                i3 = i111;
                                listSortGroups = list110;
                                i4 = i27;
                            }
                            i12 = i3;
                            list13 = listSortGroups;
                            i13 = i4;
                            Pair pair6 = new Pair(arrayList10, arrayList11);
                            List<? extends UIRecommenderItem> list111 = (List) pair6.component1();
                            CollectionsKt.addAll(arrayList4, (List) pair6.component2());
                            list7 = list111;
                        }
                        list5 = list5;
                        selectionLimit = i110;
                        i3 = i12;
                        listSortGroups = list13;
                        i4 = i13;
                        i16 = 1;
                    }
                    list8 = list5;
                    int i28 = selectionLimit;
                    int i29 = i3;
                    list9 = listSortGroups;
                    int i210 = i4;
                    int size2 = i28 - (arrayList2.size() + list7.size());
                    listTake = CollectionsKt.take(CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$lambda$0$7$$inlined$sortedByDescending$1
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            ItineraryItem itineraryItem7 = ((UIRecommenderItem) t2).getItineraryItem();
                            Double score = itineraryItem7 != null ? itineraryItem7.getScore() : null;
                            ItineraryItem itineraryItem8 = ((UIRecommenderItem) t).getItineraryItem();
                            return ComparisonsKt.compareValues(score, itineraryItem8 != null ? itineraryItem8.getScore() : null);
                        }
                    }), Integer.max(size2, 0));
                    listTake2 = CollectionsKt.take(CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState$OnboardedPreArrival$buildAdapterItemsList$lambda$0$7$$inlined$sortedByDescending$2
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            ItineraryItem itineraryItem7 = ((UIRecommenderItem) t2).getItineraryItem();
                            Double score = itineraryItem7 != null ? itineraryItem7.getScore() : null;
                            ItineraryItem itineraryItem8 = ((UIRecommenderItem) t).getItineraryItem();
                            return ComparisonsKt.compareValues(score, itineraryItem8 != null ? itineraryItem8.getScore() : null);
                        }
                    }), Integer.max(size2, 0));
                    it7 = list9.iterator();
                    i5 = 0;
                    while (it7.hasNext()) {
                        Object next9 = it7.next();
                        i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        entry = (Map.Entry) next9;
                        mustDosGroupTypeData = (MustDosGroupTypeData) entry.getKey();
                        id = mustDosGroupTypeData.getId();
                        if (id == null) {
                            i7 = -1;
                        } else {
                            i7 = WhenMappings.$EnumSwitchMapping$0[id.ordinal()];
                        }
                        list10 = listTake2;
                        if (i7 != 1) {
                            it8 = it7;
                            arrayList5 = arrayList2;
                        } else if (i7 != 2) {
                            Iterable iterable2 = (Iterable) entry.getValue();
                            arrayList5 = new ArrayList<>();
                            it13 = iterable2.iterator();
                            while (it13.hasNext()) {
                                next4 = it13.next();
                                Iterator it112 = it13;
                                Iterator it113 = it7;
                                if (CollectionsKt.contains(list8, ((UIRecommenderItem) next4).getFacilityId())) {
                                    arrayList5.add(next4);
                                }
                                it13 = it112;
                                it7 = it113;
                            }
                            it8 = it7;
                        } else {
                            it8 = it7;
                            arrayList5 = list7;
                        }
                        id2 = mustDosGroupTypeData.getId();
                        if (id2 == null) {
                            i8 = -1;
                        } else {
                            i8 = WhenMappings.$EnumSwitchMapping$0[id2.ordinal()];
                        }
                        if (i8 != 1) {
                            list11 = list;
                            i9 = i6;
                            arrayList6 = new ArrayList();
                            it9 = listTake.iterator();
                            while (it9.hasNext()) {
                                next2 = it9.next();
                                Iterator it114 = it9;
                                mustDosGroupTypeData2 = RecommenderItineraryUtils.Companion.getMustDosGroupTypeData((UIRecommenderItem) next2, itineraryAdapter4.getRecommenderThemer());
                                if (mustDosGroupTypeData2 != null) {
                                    id3 = mustDosGroupTypeData2.getId();
                                } else {
                                    id3 = null;
                                }
                                if (id3 == mustDosGroupTypeData.getId()) {
                                    arrayList6.add(next2);
                                }
                                it9 = it114;
                            }
                            listTake3 = CollectionsKt.take(arrayList6, i2);
                        } else if (i8 != 2) {
                            listTake3 = filterRecommendationsForMustDoSection(arrayList5, list, str, mustDosGroupTypeData);
                            list11 = list;
                            i9 = i6;
                        } else {
                            arrayList7 = new ArrayList();
                            it12 = list10.iterator();
                            while (it12.hasNext()) {
                                next3 = it12.next();
                                List<? extends UIRecommenderItem> list112 = list;
                                Iterator it22 = it12;
                                int i211 = i6;
                                mustDosGroupTypeData3 = RecommenderItineraryUtils.Companion.getMustDosGroupTypeData((UIRecommenderItem) next3, itineraryAdapter4.getRecommenderThemer());
                                if (mustDosGroupTypeData3 != null) {
                                    id4 = mustDosGroupTypeData3.getId();
                                } else {
                                    id4 = null;
                                }
                                if (id4 == mustDosGroupTypeData.getId()) {
                                    arrayList7.add(next3);
                                }
                                it12 = it22;
                                list = list112;
                                i6 = i211;
                            }
                            list11 = list;
                            i9 = i6;
                            listTake3 = CollectionsKt.take(arrayList7, i2);
                        }
                        listSortSectionMustDos = sortSectionMustDos(arrayList5);
                        listSortRecommendations = sortRecommendations(listTake3);
                        if (i5 == 0) {
                            itineraryAdapter4.getItems().add(makeParkSeparator(str));
                        }
                        if (listSortSectionMustDos.isEmpty()) {
                            groupRemainingDaysTitle = getGroupRemainingDaysTitle(mustDosGroupTypeData);
                            imageUrl = RecommenderImageUtils.Companion.getImageUrl(mustDosGroupTypeData.getGroupIcon(), itineraryAdapter4.getContext());
                            if (imageUrl == null) {
                                imageUrl = "";
                            }
                            String str5 = imageUrl;
                            it11 = listSortSectionMustDos.iterator();
                            while (it11.hasNext()) {
                                preArrivalMustDoItemDecorator.decorate((UIRecommenderItem) it11.next());
                            }
                            i10 = itineraryAdapter4.getRecommenderThemer().getInt(MerlinIntType.ItineraryMustDosCollapsedListMaxItems);
                            if (listSortSectionMustDos.size() > i10) {
                                listGenerateExpansionSList1s = generateExpansionSList1s(listSortSectionMustDos.subList(i10, listSortSectionMustDos.size()), mustDosGroupTypeData.getId(), groupRemainingDaysTitle);
                            } else {
                                listGenerateExpansionSList1s = null;
                            }
                            str2 = str;
                            itineraryAdapter4.getItems().add(new ItineraryMustDosContainerAdapter.ViewType(mustDosGroupTypeData, listSortSectionMustDos, groupRemainingDaysTitle, getGroupRemainingDaysSubtitle(mustDosGroupTypeData), str5, mustDosGroupTypeData.getTopPicksTitle(), mustDosGroupTypeData.getTopPicksIcon(), mustDosGroupTypeData.getAllTopPicksTitle(), mustDosGroupTypeData.getId(), str2, listGenerateExpansionSList1s));
                            list3.addAll(updateMustDoAnalytics(mustDosGroupTypeData.getId(), getGroupRemainingDaysTitle(mustDosGroupTypeData), listSortSectionMustDos));
                        } else {
                            str2 = str;
                        }
                        list12 = listSortRecommendations;
                        if (!list12.isEmpty()) {
                            it10 = listSortRecommendations.iterator();
                            while (it10.hasNext()) {
                                preArrivalRecommendedItemDecorator.decorate((UIRecommenderItem) it10.next());
                            }
                            itineraryRecommendationsContainerAdapterViewType = new ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewType(CollectionsKt.toMutableList(list12), itineraryAdapter4.getItineraryFragment());
                            if (arrayList5.isEmpty()) {
                                itineraryRecommendationsContainerAdapterViewType.setTitle(getGroupRemainingDaysTitle(mustDosGroupTypeData));
                                itineraryRecommendationsContainerAdapterViewType.setSubtitle(getGroupRemainingDaysSubtitle(mustDosGroupTypeData));
                            }
                            itineraryAdapter4.getItems().add(itineraryRecommendationsContainerAdapterViewType);
                            list3.addAll(list12);
                        }
                        if (listTake3.isEmpty()) {
                            itineraryAdapter4.getItems().add(itineraryAdapter4.buildDisclaimerFooterItem(listSortSectionMustDos));
                        }
                        if (i5 < list9.size() - 1) {
                            itineraryAdapter4.getItems().add(new DividerHorizontalLineAdapter.ViewType());
                        }
                        str = str2;
                        listTake = listTake;
                        listTake2 = list10;
                        it7 = it8;
                        list = list11;
                        i5 = i9;
                        i2 = i2;
                    }
                    itineraryAdapter3 = itineraryAdapter9;
                    it2 = it110;
                    list5 = list8;
                    selectionLimit = i28;
                    i3 = i210;
                    i16 = 1;
                }
                ItineraryAdapter itineraryAdapter10 = itineraryAdapter3;
                reminderCardContent$recommender_lib_release = itineraryAdapter10.getReminderCardContent();
                if (reminderCardContent$recommender_lib_release != null) {
                    it6 = this.gpReminderUiItemFactory.provide(reminderCardContent$recommender_lib_release, new RecommenderGpReminderUiItemFactoryProvider.ReminderCardTrackingInfo(itineraryAdapter4.getReminderCardTrackingContent(), itineraryAdapter4.determineOrderForCurrentItem(itineraryAdapter4.getItems()))).create().iterator();
                    while (it6.hasNext()) {
                        itineraryAdapter4.getItems().add((MADiffUtilAdapterItem) it6.next());
                    }
                    Unit unit3 = Unit.INSTANCE;
                }
                itineraryAdapter4.getPremierBanner$recommender_lib_release(itineraryAdapter10.getPremierPassBanners$recommender_lib_release());
                List<UIRecommenderItem> listMapBundleBanners$recommender_lib_release2 = itineraryAdapter4.mapBundleBanners$recommender_lib_release();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMapBundleBanners$recommender_lib_release2, 10));
                it3 = listMapBundleBanners$recommender_lib_release2.iterator();
                while (it3.hasNext()) {
                    arrayList.add(new RecommenderLLBundleBannerAdapter.ViewType((UIRecommenderItem) it3.next()));
                }
                itineraryAdapter4.getItems().addAll(arrayList);
                itineraryAdapter4.orderBundleBanners$recommender_lib_release();
                itineraryAdapter4.addFooters$recommender_lib_release();
                if (itineraryAdapter4.getCurrentItinerary() != null) {
                    list6 = list3;
                    it4 = list6.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it4.next();
                        UIRecommenderItem uIRecommenderItem8 = (UIRecommenderItem) next;
                        itineraryItem6 = uIRecommenderItem8.getItineraryItem();
                        if (itineraryItem6 != null) {
                            experienceId2 = itineraryItem6.getExperienceId();
                        } else {
                            experienceId2 = null;
                        }
                        if (experienceId2 == null) {
                        }
                    }
                    uIRecommenderItem = (UIRecommenderItem) next;
                    if (uIRecommenderItem != null) {
                        ancestorThemeParkId = null;
                    } else {
                        ancestorThemeParkId = null;
                    }
                    itineraryAdapter4.setSelectedParkHeaderId$recommender_lib_release(ancestorThemeParkId);
                    if (list6 instanceof Collection) {
                        it5 = list6.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                uIRecommenderItem2 = (UIRecommenderItem) it5.next();
                                itineraryItem = uIRecommenderItem2.getItineraryItem();
                                if (itineraryItem != null) {
                                    itemType = itineraryItem.getItemType();
                                } else {
                                    itemType = null;
                                }
                                if (itemType != ItineraryItem.ItemType.PP) {
                                    itineraryItem2 = uIRecommenderItem2.getItineraryItem();
                                    if (itineraryItem2 != null) {
                                        itemType2 = itineraryItem2.getItemType();
                                    } else {
                                        itemType2 = null;
                                    }
                                    if (itemType2 != ItineraryItem.ItemType.RESORT) {
                                        itineraryItem3 = uIRecommenderItem2.getItineraryItem();
                                        if (itineraryItem3 != null) {
                                            itemType3 = itineraryItem3.getItemType();
                                        } else {
                                            itemType3 = null;
                                        }
                                        if (itemType3 != ItineraryItem.ItemType.RA) {
                                            itineraryItem4 = uIRecommenderItem2.getItineraryItem();
                                            if (itineraryItem4 != null) {
                                                itemType4 = itineraryItem4.getItemType();
                                            } else {
                                                itemType4 = null;
                                            }
                                            if (itemType4 != null) {
                                                z = true;
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            } else {
                                z = true;
                                if (Intrinsics.areEqual(itineraryAdapter4.getHasOnboarded(), Boxing.boxBoolean(true))) {
                                    z2 = false;
                                }
                                itineraryAdapter4.getItems().add(0, new ItinerarySummaryParkAdapter.ItinerarySummaryParkAdapterViewType(itineraryAdapter4.getHasOnboarded(), itineraryAdapter4.getSelectedParkHeaderId(), itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getItineraryDate(), Boxing.boxBoolean(itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getItineraryErrored()), itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getHideParkSummaryImage(), itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getEditSelectionsParkId(), Boxing.boxBoolean(z2)));
                                Unit unit4 = Unit.INSTANCE;
                            }
                        }
                    } else {
                        it5 = list6.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                uIRecommenderItem2 = (UIRecommenderItem) it5.next();
                                itineraryItem = uIRecommenderItem2.getItineraryItem();
                                if (itineraryItem != null) {
                                    itemType = itineraryItem.getItemType();
                                } else {
                                    itemType = null;
                                }
                                if (itemType != ItineraryItem.ItemType.PP) {
                                    itineraryItem2 = uIRecommenderItem2.getItineraryItem();
                                    if (itineraryItem2 != null) {
                                        itemType2 = itineraryItem2.getItemType();
                                    } else {
                                        itemType2 = null;
                                    }
                                    if (itemType2 != ItineraryItem.ItemType.RESORT) {
                                        itineraryItem3 = uIRecommenderItem2.getItineraryItem();
                                        if (itineraryItem3 != null) {
                                            itemType3 = itineraryItem3.getItemType();
                                        } else {
                                            itemType3 = null;
                                        }
                                        if (itemType3 != ItineraryItem.ItemType.RA) {
                                            itineraryItem4 = uIRecommenderItem2.getItineraryItem();
                                            if (itineraryItem4 != null) {
                                                itemType4 = itineraryItem4.getItemType();
                                            } else {
                                                itemType4 = null;
                                            }
                                            if (itemType4 != null) {
                                                z = true;
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            } else {
                                z = true;
                                if (Intrinsics.areEqual(itineraryAdapter4.getHasOnboarded(), Boxing.boxBoolean(true))) {
                                    z2 = false;
                                }
                                itineraryAdapter4.getItems().add(0, new ItinerarySummaryParkAdapter.ItinerarySummaryParkAdapterViewType(itineraryAdapter4.getHasOnboarded(), itineraryAdapter4.getSelectedParkHeaderId(), itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getItineraryDate(), Boxing.boxBoolean(itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getItineraryErrored()), itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getHideParkSummaryImage(), itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getEditSelectionsParkId(), Boxing.boxBoolean(z2)));
                                Unit unit5 = Unit.INSTANCE;
                            }
                        }
                    }
                    z2 = z;
                    itineraryAdapter4.getItems().add(0, new ItinerarySummaryParkAdapter.ItinerarySummaryParkAdapterViewType(itineraryAdapter4.getHasOnboarded(), itineraryAdapter4.getSelectedParkHeaderId(), itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getItineraryDate(), Boxing.boxBoolean(itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getItineraryErrored()), itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getHideParkSummaryImage(), itineraryAdapter4.getItinerarySummaryPark$recommender_lib_release().getEditSelectionsParkId(), Boxing.boxBoolean(z2)));
                    Unit unit6 = Unit.INSTANCE;
                }
                itineraryAdapter4.trackItineraryLoad$recommender_lib_release(list3, itineraryAdapter4.getCurrentItinerary(), itineraryAdapter4.collectUserAlertsForAnalytics$recommender_lib_release(), list4);
                itineraryAdapter4.sendUserAlertAnalytics$recommender_lib_release();
                itineraryAdapter4.notifyAllChanged$recommender_lib_release();
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState$Stub;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapterState;", "<init>", "()V", "buildAdapterItemsList", "", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Stub extends ItineraryAdapterState {
        public static final int $stable = 0;

        @NotNull
        public static final Stub INSTANCE = new Stub();

        private Stub() {
            super(null);
        }

        @Override // com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapterState
        @Nullable
        public Object buildAdapterItemsList(@NotNull ItineraryAdapter itineraryAdapter, @NotNull Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ ItineraryAdapterState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    protected final void addFooters() {
    }

    protected final void addHeaders() {
    }

    @Nullable
    public abstract Object buildAdapterItemsList(@NotNull ItineraryAdapter itineraryAdapter, @NotNull Continuation<? super Unit> continuation);

    private ItineraryAdapterState() {
    }
}
