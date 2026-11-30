package com.disney.wdpro.my_plans_ui.util;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.model.UIDlrResortItem;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.my_plans_ui.model.UIHotelBenefitItem;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UINonStandardFastPassItem;
import com.disney.wdpro.my_plans_ui.model.UIResortItem;
import com.disney.wdpro.my_plans_ui.model.UITruncatedDlrResortItem;
import com.disney.wdpro.my_plans_ui.model.UITruncatedResortItem;
import com.disney.wdpro.my_plans_ui.model.transformer.DlrResortItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformerUtils;
import com.disney.wdpro.my_plans_ui.model.transformer.ResortItemTransformer;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.d2;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import com.google.common.collect.z;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/UIItineraryItemUtils;", "", "<init>", "()V", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UIItineraryItemUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0007JU\u0010\u001c\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000f0\u001b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00190\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(J#\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180)2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/UIItineraryItemUtils$Companion;", "", "<init>", "()V", "Ljava/util/Comparator;", "Lcom/disney/wdpro/my_plans_ui/model/UIItineraryItem;", "orderNonStandardFastPassAllDay", "()Ljava/util/Comparator;", "", "items", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/my_plans_ui/model/UINonStandardFastPassItem;", "getPlansByDescendingDatesRange", "(Ljava/util/List;Lcom/disney/wdpro/commons/x;)Ljava/util/List;", "", "removeExpiredEECs", "(Ljava/util/List;)Ljava/util/List;", "sortItems", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "", "", "", "itineraryItemsMultimap", "Ljava/util/LinkedHashMap;", "getItineraryItemsGroupedByDateAndSortedByType", "(Landroid/content/Context;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Ljava/util/Map;Lcom/disney/wdpro/commons/x;)Ljava/util/LinkedHashMap;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "itineraryItem", "Lcom/disney/wdpro/my_plans_ui/model/transformer/ItineraryItemTransformerUtils;", "itineraryItemTransformerUtils", "createTruncatedResortCards", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/my_plans_ui/model/transformer/ItineraryItemTransformerUtils;)Ljava/util/List;", "Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;", "uiEECItem", "", "isDetailScreenDisplayable", "(Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;)Z", "Lcom/google/common/base/k;", "getGroupByStartDateFunction", "(Lcom/disney/wdpro/commons/x;)Lcom/google/common/base/k;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String getGroupByStartDateFunction$lambda$0(x xVar, UIItineraryItem uIItineraryItem) {
            if (uIItineraryItem instanceof UITruncatedResortItem) {
                return xVar.y().format(((UITruncatedResortItem) uIItineraryItem).getDate());
            }
            SimpleDateFormat simpleDateFormatY = xVar.y();
            Intrinsics.checkNotNull(uIItineraryItem);
            return simpleDateFormatY.format(uIItineraryItem.getStartDate());
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final List<UINonStandardFastPassItem> getPlansByDescendingDatesRange(List<? extends UIItineraryItem> items, final x time) {
            e0 e0VarP = e0.p(items);
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.my_plans_ui.util.f
                public final Object invoke(Object obj) {
                    return UIItineraryItemUtils.Companion.getPlansByDescendingDatesRange$lambda$0((UIItineraryItem) obj);
                }
            };
            e0 e0VarK = e0VarP.y(new com.google.common.base.k() { // from class: com.disney.wdpro.my_plans_ui.util.g
                public final Object apply(Object obj) {
                    return UIItineraryItemUtils.Companion.getPlansByDescendingDatesRange$lambda$1(function1, obj);
                }
            }).k(new t() { // from class: com.disney.wdpro.my_plans_ui.util.h
                public final boolean apply(Object obj) {
                    return UIItineraryItemUtils.Companion.getPlansByDescendingDatesRange$lambda$2(obj);
                }
            });
            final Function2 function2 = new Function2() { // from class: com.disney.wdpro.my_plans_ui.util.i
                public final Object invoke(Object obj, Object obj2) {
                    return Integer.valueOf(UIItineraryItemUtils.Companion.getPlansByDescendingDatesRange$lambda$3(time, (UINonStandardFastPassItem) obj, (UINonStandardFastPassItem) obj2));
                }
            };
            v0 v0VarX = e0VarK.x(new Comparator() { // from class: com.disney.wdpro.my_plans_ui.util.j
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return UIItineraryItemUtils.Companion.getPlansByDescendingDatesRange$lambda$4(function2, obj, obj2);
                }
            });
            Intrinsics.checkNotNullExpressionValue(v0VarX, "toSortedList(...)");
            return CollectionsKt.toList(CollectionsKt.filterNotNull(v0VarX));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final UINonStandardFastPassItem getPlansByDescendingDatesRange$lambda$0(UIItineraryItem uIItineraryItem) {
            if ((uIItineraryItem instanceof UIHotelBenefitItem) || (uIItineraryItem instanceof UINonStandardFastPassItem)) {
                return (UINonStandardFastPassItem) uIItineraryItem;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final UINonStandardFastPassItem getPlansByDescendingDatesRange$lambda$1(Function1 function1, Object obj) {
            return (UINonStandardFastPassItem) function1.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean getPlansByDescendingDatesRange$lambda$2(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj instanceof UIHotelBenefitItem) {
                return true;
            }
            return (obj instanceof UINonStandardFastPassItem) && !((UINonStandardFastPassItem) obj).isDAS();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int getPlansByDescendingDatesRange$lambda$3(x xVar, UINonStandardFastPassItem uINonStandardFastPassItem, UINonStandardFastPassItem uINonStandardFastPassItem2) {
            return xVar.f(uINonStandardFastPassItem != null ? uINonStandardFastPassItem.getStartDate() : null, uINonStandardFastPassItem != null ? uINonStandardFastPassItem.getEndDate() : null) - xVar.f(uINonStandardFastPassItem2 != null ? uINonStandardFastPassItem2.getStartDate() : null, uINonStandardFastPassItem2 != null ? uINonStandardFastPassItem2.getEndDate() : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int getPlansByDescendingDatesRange$lambda$4(Function2 function2, Object obj, Object obj2) {
            return ((Number) function2.invoke(obj, obj2)).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final Comparator<UIItineraryItem> orderNonStandardFastPassAllDay() {
            return new Comparator() { // from class: com.disney.wdpro.my_plans_ui.util.d
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return UIItineraryItemUtils.Companion.orderNonStandardFastPassAllDay$lambda$0((UIItineraryItem) obj, (UIItineraryItem) obj2);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int orderNonStandardFastPassAllDay$lambda$0(UIItineraryItem uIItineraryItem, UIItineraryItem uIItineraryItem2) {
            if ((uIItineraryItem instanceof UINonStandardFastPassItem) && (uIItineraryItem2 instanceof UINonStandardFastPassItem)) {
                return Boolean.compare(((UINonStandardFastPassItem) uIItineraryItem).isAllDay(), ((UINonStandardFastPassItem) uIItineraryItem2).isAllDay());
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final List<UIItineraryItem> removeExpiredEECs(List<? extends UIItineraryItem> items) {
            e0 e0VarP = e0.p(items);
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.my_plans_ui.util.k
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(UIItineraryItemUtils.Companion.removeExpiredEECs$lambda$0((UIItineraryItem) obj));
                }
            };
            v0 v0VarT = e0VarP.k(new t() { // from class: com.disney.wdpro.my_plans_ui.util.l
                public final boolean apply(Object obj) {
                    return UIItineraryItemUtils.Companion.removeExpiredEECs$lambda$1(function1, obj);
                }
            }).t();
            Intrinsics.checkNotNullExpressionValue(v0VarT, "toList(...)");
            return v0VarT;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean removeExpiredEECs$lambda$0(UIItineraryItem uIItineraryItem) {
            if (!(uIItineraryItem instanceof UIEECItem)) {
                return true;
            }
            Date dateV = x.v();
            Date startDate = ((UIEECItem) uIItineraryItem).getStartDate();
            Intrinsics.checkNotNullExpressionValue(startDate, "getStartDate(...)");
            return MyPlansDateUtils.addOrSubtractMinutesToDate(startDate, 90).after(dateV);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean removeExpiredEECs$lambda$1(Function1 function1, Object obj) {
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final Comparator<UIItineraryItem> sortItems() {
            return new Comparator() { // from class: com.disney.wdpro.my_plans_ui.util.e
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return UIItineraryItemUtils.Companion.sortItems$lambda$0((UIItineraryItem) obj, (UIItineraryItem) obj2);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int sortItems$lambda$0(UIItineraryItem uIItineraryItem, UIItineraryItem uIItineraryItem2) {
            return z.k().g(uIItineraryItem.getStartDate(), uIItineraryItem2.getStartDate(), d2.natural().nullsLast()).g(Integer.valueOf(uIItineraryItem.getPriorityLevel()), Integer.valueOf(uIItineraryItem2.getPriorityLevel()), d2.natural()).g(uIItineraryItem, uIItineraryItem2, UIItineraryItemUtils.INSTANCE.orderNonStandardFastPassAllDay()).g(uIItineraryItem.getName(), uIItineraryItem2.getName(), d2.natural().nullsLast()).g(uIItineraryItem.getFacilityName(), uIItineraryItem2.getFacilityName(), d2.natural().nullsLast()).j();
        }

        @JvmStatic
        @NotNull
        public final List<UIItineraryItem> createTruncatedResortCards(@NotNull ItineraryItem itineraryItem, @NotNull x time, @NotNull ItineraryItemTransformerUtils itineraryItemTransformerUtils) {
            Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(itineraryItemTransformerUtils, "itineraryItemTransformerUtils");
            Calendar calendarX = time.x();
            Intrinsics.checkNotNullExpressionValue(calendarX, "getNowTrimedCalendar(...)");
            Date dateR = time.R(itineraryItem.getStartDateTime());
            if (dateR.after(calendarX.getTime()) || time.K(calendarX.getTime(), itineraryItem.getStartDateTime())) {
                Calendar calendarI = time.i();
                calendarI.setTime(itineraryItem.getStartDateTime());
                calendarI.add(5, 1);
                calendarX.setTime(time.R(calendarI.getTime()));
            }
            Calendar calendarI2 = time.i();
            calendarI2.setTime(itineraryItem.getEndDateTime());
            calendarI2.add(5, 1);
            Date dateR2 = time.R(calendarI2.getTime());
            ArrayList arrayListI = n1.i();
            Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
            while (calendarX.getTime().before(dateR2)) {
                if (itineraryItem instanceof ResortItem) {
                    UIResortItem uIResortItemTransform = new ResortItemTransformer(UITruncatedResortItem.class, itineraryItemTransformerUtils).transform((ResortItem) itineraryItem, 0);
                    Intrinsics.checkNotNull(uIResortItemTransform, "null cannot be cast to non-null type com.disney.wdpro.my_plans_ui.model.UITruncatedResortItem");
                    UITruncatedResortItem uITruncatedResortItem = (UITruncatedResortItem) uIResortItemTransform;
                    uITruncatedResortItem.setDate(calendarX.getTime());
                    arrayListI.add(uITruncatedResortItem);
                } else if (itineraryItem instanceof DlrResortItem) {
                    if (time.L(calendarX.getTime().getTime()) && calendarX.getTime().after(dateR) && arrayListI.size() == 0) {
                        UIDlrResortItem uIDlrResortItemTransform = new DlrResortItemTransformer(UIDlrResortItem.class).transform((DlrResortItem) itineraryItem, 0);
                        Intrinsics.checkNotNull(uIDlrResortItemTransform, "null cannot be cast to non-null type com.disney.wdpro.my_plans_ui.model.UIDlrResortItem");
                        uIDlrResortItemTransform.setStartDate(calendarX.getTime());
                        arrayListI.add(uIDlrResortItemTransform);
                    } else {
                        UIDlrResortItem uIDlrResortItemTransform2 = new DlrResortItemTransformer(UITruncatedDlrResortItem.class).transform((DlrResortItem) itineraryItem, 0);
                        Intrinsics.checkNotNull(uIDlrResortItemTransform2, "null cannot be cast to non-null type com.disney.wdpro.my_plans_ui.model.UITruncatedDlrResortItem");
                        UITruncatedDlrResortItem uITruncatedDlrResortItem = (UITruncatedDlrResortItem) uIDlrResortItemTransform2;
                        uITruncatedDlrResortItem.setDate(calendarX.getTime());
                        arrayListI.add(uITruncatedDlrResortItem);
                    }
                }
                calendarX.add(5, 1);
            }
            return arrayListI;
        }

        @JvmStatic
        @NotNull
        public final com.google.common.base.k<UIItineraryItem, String> getGroupByStartDateFunction(@NotNull final x time) {
            Intrinsics.checkNotNullParameter(time, "time");
            return new com.google.common.base.k() { // from class: com.disney.wdpro.my_plans_ui.util.c
                public final Object apply(Object obj) {
                    return UIItineraryItemUtils.Companion.getGroupByStartDateFunction$lambda$0(time, (UIItineraryItem) obj);
                }
            };
        }

        @JvmStatic
        @NotNull
        public final LinkedHashMap<String, List<UIItineraryItem>> getItineraryItemsGroupedByDateAndSortedByType(@NotNull Context context, @NotNull MyPlansRepository myPlansRepository, @NotNull Map<String, ? extends Collection<? extends UIItineraryItem>> itineraryItemsMultimap, @NotNull x time) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
            Intrinsics.checkNotNullParameter(itineraryItemsMultimap, "itineraryItemsMultimap");
            Intrinsics.checkNotNullParameter(time, "time");
            LinkedHashMap<String, List<UIItineraryItem>> linkedHashMapX = q1.x();
            Intrinsics.checkNotNullExpressionValue(linkedHashMapX, "newLinkedHashMap(...)");
            ArrayList<String> arrayListJ = n1.j(itineraryItemsMultimap.keySet());
            Intrinsics.checkNotNullExpressionValue(arrayListJ, "newArrayList(...)");
            CollectionsKt.sort(arrayListJ);
            for (String str : arrayListJ) {
                Collection<? extends UIItineraryItem> collection = itineraryItemsMultimap.get(str);
                Intrinsics.checkNotNull(collection);
                List<? extends UIItineraryItem> listJ = n1.j(collection);
                Intrinsics.checkNotNullExpressionValue(listJ, "newArrayList(...)");
                Collections.sort(listJ, sortItems());
                for (UINonStandardFastPassItem uINonStandardFastPassItem : getPlansByDescendingDatesRange(listJ, time)) {
                    if (uINonStandardFastPassItem.isAllDay() && time.f(uINonStandardFastPassItem.getStartDate(), uINonStandardFastPassItem.getEndDate()) > 1) {
                        Date endDate = uINonStandardFastPassItem.getEndDate();
                        Intrinsics.checkNotNullExpressionValue(endDate, "getEndDate(...)");
                        Date previousDayOfDate = MyPlansDateUtils.getPreviousDayOfDate(endDate);
                        Date startDate = uINonStandardFastPassItem.getStartDate();
                        Intrinsics.checkNotNullExpressionValue(startDate, "getStartDate(...)");
                        String rangeDateStickyHeader = MyPlansDateUtils.getRangeDateStickyHeader(startDate, previousDayOfDate, time);
                        List<UIItineraryItem> listI = linkedHashMapX.containsKey(rangeDateStickyHeader) ? linkedHashMapX.get(rangeDateStickyHeader) : n1.i();
                        Intrinsics.checkNotNull(listI);
                        listI.add(uINonStandardFastPassItem);
                        linkedHashMapX.put(rangeDateStickyHeader, listI);
                        listJ.remove(uINonStandardFastPassItem);
                    }
                }
                List<UIItineraryItem> listRemoveExpiredEECs = removeExpiredEECs(listJ);
                if (!listRemoveExpiredEECs.isEmpty()) {
                    linkedHashMapX.put(MyPlansDateUtils.getDateStickyHeader(context, myPlansRepository, str, time), listRemoveExpiredEECs);
                }
            }
            return linkedHashMapX;
        }

        @JvmStatic
        public final boolean isDetailScreenDisplayable(@NotNull UIEECItem uiEECItem) {
            Intrinsics.checkNotNullParameter(uiEECItem, "uiEECItem");
            return (uiEECItem.getStartDate() == null || y.b(uiEECItem.getFacilityId()) || y.b(uiEECItem.getName()) || y.b(uiEECItem.getConfirmationNumber()) || com.disney.wdpro.commons.utils.d.a(uiEECItem.getGuestList())) ? false : true;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final List<UIItineraryItem> createTruncatedResortCards(@NotNull ItineraryItem itineraryItem, @NotNull x xVar, @NotNull ItineraryItemTransformerUtils itineraryItemTransformerUtils) {
        return INSTANCE.createTruncatedResortCards(itineraryItem, xVar, itineraryItemTransformerUtils);
    }

    @JvmStatic
    @NotNull
    public static final com.google.common.base.k<UIItineraryItem, String> getGroupByStartDateFunction(@NotNull x xVar) {
        return INSTANCE.getGroupByStartDateFunction(xVar);
    }

    @JvmStatic
    @NotNull
    public static final LinkedHashMap<String, List<UIItineraryItem>> getItineraryItemsGroupedByDateAndSortedByType(@NotNull Context context, @NotNull MyPlansRepository myPlansRepository, @NotNull Map<String, ? extends Collection<? extends UIItineraryItem>> map, @NotNull x xVar) {
        return INSTANCE.getItineraryItemsGroupedByDateAndSortedByType(context, myPlansRepository, map, xVar);
    }

    @JvmStatic
    private static final List<UINonStandardFastPassItem> getPlansByDescendingDatesRange(List<? extends UIItineraryItem> list, x xVar) {
        return INSTANCE.getPlansByDescendingDatesRange(list, xVar);
    }

    @JvmStatic
    public static final boolean isDetailScreenDisplayable(@NotNull UIEECItem uIEECItem) {
        return INSTANCE.isDetailScreenDisplayable(uIEECItem);
    }

    @JvmStatic
    private static final Comparator<UIItineraryItem> orderNonStandardFastPassAllDay() {
        return INSTANCE.orderNonStandardFastPassAllDay();
    }

    @JvmStatic
    private static final List<UIItineraryItem> removeExpiredEECs(List<? extends UIItineraryItem> list) {
        return INSTANCE.removeExpiredEECs(list);
    }

    @JvmStatic
    private static final Comparator<UIItineraryItem> sortItems() {
        return INSTANCE.sortItems();
    }
}
