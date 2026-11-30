package com.disney.wdpro.facilityui.viewmodels;

import android.content.Context;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.FeaturedFilter;
import com.disney.wdpro.facilityui.model.finderfilter.DynamicLocationFilterItem;
import com.disney.wdpro.facilityui.model.finderfilter.FilterSelections;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.model.finderfilter.FiltersQueryEvent;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFilterCategory;
import com.disney.wdpro.facilityui.views.category_selector.FilterButtonState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 ®\u00012\u00020\u0001:\u0002¯\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u00122\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J/\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJA\u0010&\u001a\u00020%2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010#2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020\u00122\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eH\u0002¢\u0006\u0004\b(\u0010\u0014J#\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0 2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b,\u0010-J\u001d\u0010/\u001a\u00020\u00122\f\u0010.\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u0002022\u0006\u00101\u001a\u00020\u001bH\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u001bH\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u001bH\u0002¢\u0006\u0004\b7\u00106J\u0017\u00108\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u001bH\u0002¢\u0006\u0004\b8\u00106J\u0017\u00109\u001a\u0002022\u0006\u00101\u001a\u00020\u001bH\u0002¢\u0006\u0004\b9\u00104J\u0017\u0010:\u001a\u0002022\u0006\u00101\u001a\u00020\u001bH\u0002¢\u0006\u0004\b:\u00104J\u0017\u0010;\u001a\u0002022\u0006\u00101\u001a\u00020\u001bH\u0002¢\u0006\u0004\b;\u00104J\u001f\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010 2\u0006\u0010<\u001a\u00020\u001bH\u0002¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u00020\u001b2\b\u0010?\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b@\u0010AJ!\u0010D\u001a\u0002022\u0006\u0010C\u001a\u00020B2\b\u0010?\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u0004\u0018\u00010\u001b2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bF\u0010GJ\u0019\u0010H\u001a\u0004\u0018\u00010\u000f2\u0006\u0010<\u001a\u00020\u001bH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020BH\u0002¢\u0006\u0004\bK\u0010GJ\u0017\u0010L\u001a\u0002022\u0006\u0010J\u001a\u00020BH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u001bH\u0002¢\u0006\u0004\bN\u0010OJ)\u0010R\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020P2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\u0012¢\u0006\u0004\bT\u0010\u001fJ\u0019\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0 0U¢\u0006\u0004\bV\u0010WJ\u0013\u0010X\u001a\b\u0012\u0004\u0012\u0002020U¢\u0006\u0004\bX\u0010WJ\u0015\u0010Y\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bY\u0010ZJ#\u0010[\u001a\u00020\u00122\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e¢\u0006\u0004\b[\u0010\u0014J!\u0010\\\u001a\u00020\u00122\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\\\u0010\u0014J\r\u0010]\u001a\u00020\u0012¢\u0006\u0004\b]\u0010\u001fJ5\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010^\u001a\u00020\u001b2\u0012\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020\u00122\b\b\u0002\u0010b\u001a\u000202¢\u0006\u0004\bc\u0010dJ\u0019\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\be\u0010fJ\r\u0010h\u001a\u00020g¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020\u0012¢\u0006\u0004\bj\u0010\u001fJ\u0015\u0010l\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u001b¢\u0006\u0004\bl\u00106J\u001d\u0010n\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u001b2\u0006\u0010m\u001a\u00020\u001b¢\u0006\u0004\bn\u0010oJ\r\u0010p\u001a\u00020\u0012¢\u0006\u0004\bp\u0010\u001fJ\r\u0010q\u001a\u00020\u0012¢\u0006\u0004\bq\u0010\u001fJ!\u0010t\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\u001b2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010r¢\u0006\u0004\bt\u0010uJ\u0019\u0010v\u001a\u00020\u00122\n\b\u0002\u0010s\u001a\u0004\u0018\u00010r¢\u0006\u0004\bv\u0010wJ'\u0010y\u001a\u0002022\u0006\u0010<\u001a\u00020\u001b2\u0006\u0010x\u001a\u00020\u000f2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\by\u0010zJ\u0013\u0010|\u001a\b\u0012\u0004\u0012\u00020{0 ¢\u0006\u0004\b|\u0010}R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010~R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u007fR\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0080\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0081\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0082\u0001R\u001f\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020B0 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R#\u0010\u0085\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0 0U8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001e\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u0002020\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001e\u0010\"\u001a\t\u0012\u0004\u0012\u00020!0\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\"\u0010\u0084\u0001R\u001f\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b$\u0010\u008b\u0001R\u0019\u0010\u008c\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008d\u0001R*\u0010\u008f\u0001\u001a\u0004\u0018\u00010r8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0005\b\u0093\u0001\u0010wR\u001e\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R#\u0010\u0098\u0001\u001a\t\u0012\u0004\u0012\u00020P0\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R#\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u0099\u0001\u001a\u0006\b\u009d\u0001\u0010\u009b\u0001R%\u0010\u009e\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u0099\u0001\u001a\u0006\b\u009f\u0001\u0010\u009b\u0001R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010£\u0001R(\u0010s\u001a\u0004\u0018\u00010r8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bs\u0010\u0090\u0001\u001a\u0006\b¤\u0001\u0010\u0092\u0001\"\u0005\b¥\u0001\u0010wR+\u0010¦\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0019\u0010¨\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u009a\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R5\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0 2\r\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0 8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b¬\u0001\u0010\u0084\u0001\u001a\u0005\b\u00ad\u0001\u0010}¨\u0006°\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/d0;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/i;", "facetCategoryConfig", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/facilityui/manager/n;Lcom/disney/wdpro/facilityui/manager/i;Lcom/disney/wdpro/commons/utils/l;)V", "Lcom/google/common/collect/r1;", "Lcom/disney/wdpro/support/filter/u;", "Lcom/disney/wdpro/support/filter/w;", "selectedFilterItems", "", "s0", "(Lcom/google/common/collect/r1;)V", "K", "currentSelection", "L", "(Lcom/google/common/collect/r1;)Lcom/google/common/collect/r1;", "", "Lkotlin/Pair;", "", "L0", "()Ljava/util/Set;", "H", "()V", "", "Lcom/disney/wdpro/support/filter/c;", "finderFilterGroupList", "Lcom/google/common/collect/v0;", "selectedLocations", "Lcom/disney/wdpro/facilityui/model/finderfilter/FilterSelections;", "M", "(Ljava/util/List;Lcom/google/common/collect/v0;Lcom/google/common/collect/r1;)Lcom/disney/wdpro/facilityui/model/finderfilter/FilterSelections;", "J0", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/facilityui/model/finderfilter/g;", "event", "w0", "(Lcom/disney/wdpro/commons/t;)Ljava/util/List;", "filterGroups", "B0", "(Ljava/util/List;)V", "filterId", "", "v0", "(Ljava/lang/String;)Z", "N0", "(Ljava/lang/String;)V", "O0", "Q", "M0", "P0", "u0", "filterGroupId", "k0", "(Ljava/lang/String;)Ljava/util/List;", "currentGroupId", "X", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/facility/model/FeaturedFilter;", "entry", "t0", "(Lcom/disney/wdpro/facility/model/FeaturedFilter;Ljava/lang/String;)Z", "U", "(Lcom/disney/wdpro/facility/model/FeaturedFilter;)Ljava/lang/String;", "T", "(Ljava/lang/String;)Lcom/disney/wdpro/support/filter/u;", "filter", "p0", "q0", "(Lcom/disney/wdpro/facility/model/FeaturedFilter;)Z", "m0", "()Ljava/lang/String;", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "filterState", "H0", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;Lcom/google/common/collect/r1;)V", "F0", "Landroidx/lifecycle/m0;", "i0", "()Landroidx/lifecycle/m0;", "W", "r0", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;)V", "Q0", "F", "G", "groupId", "filterItems", "C0", "(Ljava/lang/String;Lcom/google/common/collect/r1;)Lcom/google/common/collect/r1;", "sendAnalytics", "I", "(Z)V", "j0", "()Lcom/google/common/collect/r1;", "Lro/q;", "Y", "()Lro/q;", "y0", "action", "R", "overrideFilterList", "S", "(Ljava/lang/String;Ljava/lang/String;)V", "G0", "x0", "", "maxContractedRows", "z0", "(Ljava/lang/String;Ljava/lang/Integer;)V", "A0", "(Ljava/lang/Integer;)V", "group", "N", "(Ljava/lang/String;Lcom/disney/wdpro/support/filter/u;Lcom/disney/wdpro/facilityui/manager/i;)Z", "Lcom/disney/wdpro/facilityui/views/category_selector/f;", "a0", "()Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/disney/wdpro/facilityui/manager/i;", "Lcom/disney/wdpro/commons/utils/l;", "featuredFilters", "Ljava/util/List;", "filterGroupList", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/r0;", "enableControls", "Landroidx/lifecycle/r0;", "", "Lcom/google/common/collect/v0;", "analyticsFinderViewType", "Ljava/lang/String;", "finderViewType", "sheetState", "Ljava/lang/Integer;", "getSheetState", "()Ljava/lang/Integer;", "K0", "Landroidx/lifecycle/p0;", "categoryFiltersRequest", "Landroidx/lifecycle/p0;", "Lcom/disney/wdpro/commons/livedata/b;", "filterApplied", "Lcom/disney/wdpro/commons/livedata/b;", "Z", "()Lcom/disney/wdpro/commons/livedata/b;", "filterClosed", "h0", "filterPopupOpenFilter", "l0", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "categoryListItem", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "Lcom/google/common/collect/r1;", "n0", "setMaxContractedRows", "selectionSnapshotAtOpen", "Ljava/util/Set;", "isPersistentMode", "persistedSelections", "Lcom/disney/wdpro/facilityui/model/finderfilter/FilterSelections;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "nonCollapsibleGroups", "o0", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFilterViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FilterViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,809:1\n1586#2:810\n1661#2,3:811\n3347#2,10:814\n1586#2:824\n1661#2,3:825\n1391#2:828\n1480#2,5:829\n1915#2,2:834\n1586#2:836\n1661#2,3:837\n1391#2:840\n1480#2,5:841\n1915#2,2:846\n1586#2:848\n1661#2,3:849\n777#2:852\n873#2,2:853\n1391#2:855\n1480#2,5:856\n777#2:861\n873#2:862\n874#2:864\n1915#2:865\n1915#2,2:866\n1916#2:868\n1807#2,3:869\n1807#2,3:872\n1080#2:875\n1642#2,10:876\n1915#2:886\n1916#2:888\n1652#2:889\n1807#2,3:890\n1642#2,10:893\n1915#2:903\n1807#2,3:904\n1807#2,3:907\n1916#2:911\n1652#2:912\n1#3:863\n1#3:887\n1#3:910\n*S KotlinDebug\n*F\n+ 1 FilterViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FilterViewModel\n*L\n305#1:810\n305#1:811,3\n347#1:814,10\n352#1:824\n352#1:825,3\n353#1:828\n353#1:829,5\n353#1:834,2\n358#1:836\n358#1:837,3\n360#1:840\n360#1:841,5\n360#1:846,2\n404#1:848\n404#1:849,3\n415#1:852\n415#1:853,2\n421#1:855\n421#1:856,5\n421#1:861\n421#1:862\n421#1:864\n425#1:865\n426#1:866,2\n425#1:868\n504#1:869,3\n540#1:872,3\n582#1:875\n584#1:876,10\n584#1:886\n584#1:888\n584#1:889\n630#1:890,3\n681#1:893,10\n681#1:903\n766#1:904,3\n775#1:907,3\n681#1:911\n681#1:912\n584#1:887\n681#1:910\n*E\n"})
public final class d0 extends androidx.lifecycle.r1 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private String analyticsFinderViewType;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final androidx.lifecycle.p0<Unit> categoryFiltersRequest;

    @Nullable
    private CategoryListItem categoryListItem;

    @NotNull
    private final Context context;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> enableControls;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.i facetCategoryConfig;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n facilityUIManager;

    @NotNull
    private List<FeaturedFilter> featuredFilters;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<FilterState> filterApplied;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Unit> filterClosed;

    @NotNull
    private final androidx.lifecycle.m0<List<com.disney.wdpro.support.filter.u>> filterGroupList;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<String> filterPopupOpenFilter;

    @NotNull
    private List<com.disney.wdpro.support.filter.c> finderFilterGroupList;
    private String finderViewType;

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;
    private boolean isPersistentMode;

    @Nullable
    private Integer maxContractedRows;

    @NotNull
    private List<String> nonCollapsibleGroups;

    @Nullable
    private FilterSelections persistedSelections;

    @NotNull
    private com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> selectedFilterItems;

    @Nullable
    private com.google.common.collect.v0<com.disney.wdpro.support.filter.w> selectedLocations;

    @NotNull
    private Set<Pair<String, String>> selectionSnapshotAtOpen;

    @Nullable
    private Integer sheetState;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.d0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\u00020\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0007J\u0015\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/d0$a;", "", "<init>", "()V", "", "input", "g", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/google/common/collect/r1;", "Lcom/disney/wdpro/support/filter/u;", "Lcom/disney/wdpro/support/filter/w;", "selectedFilters", "category", "f", "(Lcom/google/common/collect/r1;Ljava/lang/String;)Ljava/lang/String;", "deltaSelected", "", "isFeatured", "d", "(Lcom/google/common/collect/r1;Z)Ljava/lang/String;", "id", "h", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "j", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFilterViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FilterViewModel$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,809:1\n1586#2:810\n1661#2,3:811\n777#2:814\n873#2,2:815\n1586#2:817\n1661#2,3:818\n1586#2:821\n1661#2,3:822\n1642#2,10:825\n1915#2:835\n1916#2:837\n1652#2:838\n777#2:839\n873#2,2:840\n777#2:842\n873#2,2:843\n1#3:836\n1#3:845\n*S KotlinDebug\n*F\n+ 1 FilterViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FilterViewModel$Companion\n*L\n108#1:810\n108#1:811,3\n116#1:814\n116#1:815,2\n119#1:817\n119#1:818,3\n124#1:821\n124#1:822,3\n154#1:825,10\n154#1:835\n154#1:837\n154#1:838\n175#1:839\n175#1:840,2\n189#1:842\n189#1:843,2\n154#1:836\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence e(com.disney.wdpro.support.filter.w wVar) {
            Companion companion = d0.INSTANCE;
            String value = wVar.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return companion.j(value);
        }

        private final String g(String input) {
            return new Regex("[':]").replace(input, "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence i(String str) {
            Intrinsics.checkNotNullParameter(str, "segment");
            if (str.length() <= 0) {
                return str;
            }
            char upperCase = Character.toUpperCase(str.charAt(0));
            String strSubstring = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return upperCase + strSubstring;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence k(String str) {
            Intrinsics.checkNotNullParameter(str, "word");
            if (str.length() <= 0) {
                return str;
            }
            char upperCase = Character.toUpperCase(str.charAt(0));
            String strSubstring = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return upperCase + strSubstring;
        }

        @NotNull
        public final String d(@NotNull com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> deltaSelected, boolean isFeatured) {
            String str;
            Intrinsics.checkNotNullParameter(deltaSelected, "deltaSelected");
            Set<Map.Entry> setEntrySet = deltaSelected.e().entrySet();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : setEntrySet) {
                com.disney.wdpro.support.filter.u uVar = (com.disney.wdpro.support.filter.u) entry.getKey();
                Collection collection = (Collection) entry.getValue();
                if (collection.isEmpty()) {
                    str = null;
                } else {
                    Companion companion = d0.INSTANCE;
                    String strM1 = uVar.m1();
                    Intrinsics.checkNotNullExpressionValue(strM1, "getGroupTitle(...)");
                    String strH = companion.h(strM1);
                    Intrinsics.checkNotNull(collection);
                    str = strH + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + CollectionsKt.joinToString$default(collection, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.a0
                        public final Object invoke(Object obj) {
                            return d0.Companion.e((com.disney.wdpro.support.filter.w) obj);
                        }
                    }, 30, (Object) null);
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ";", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            if (!isFeatured || strJoinToString$default.length() <= 0) {
                return strJoinToString$default;
            }
            return "Featured" + strJoinToString$default;
        }

        @NotNull
        public final String f(@NotNull com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> selectedFilters, @NotNull String category) {
            Intrinsics.checkNotNullParameter(selectedFilters, "selectedFilters");
            Intrinsics.checkNotNullParameter(category, "category");
            Collection collectionA = selectedFilters.a();
            Intrinsics.checkNotNullExpressionValue(collectionA, "entries(...)");
            Collection collection = collectionA;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                com.disney.wdpro.support.filter.w wVar = (com.disney.wdpro.support.filter.w) ((Map.Entry) it.next()).getValue();
                arrayList.add(wVar instanceof DynamicLocationFilterItem ? ((DynamicLocationFilterItem) wVar).getSubGroup() : "");
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            Set set = CollectionsKt.toSet(arrayList2);
            com.google.common.collect.v1<com.disney.wdpro.support.filter.u> v1VarB = selectedFilters.b();
            Intrinsics.checkNotNullExpressionValue(v1VarB, "keys(...)");
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(v1VarB, 10));
            for (com.disney.wdpro.support.filter.u uVar : v1VarB) {
                Companion companion = d0.INSTANCE;
                String strM1 = uVar.m1();
                Intrinsics.checkNotNullExpressionValue(strM1, "getGroupTitle(...)");
                arrayList3.add(companion.g(strM1));
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(SetsKt.plus(CollectionsKt.toSet(arrayList3), set), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            Collection collectionA2 = selectedFilters.a();
            Intrinsics.checkNotNullExpressionValue(collectionA2, "entries(...)");
            Collection<Map.Entry> collection2 = collectionA2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection2, 10));
            for (Map.Entry entry : collection2) {
                Companion companion2 = d0.INSTANCE;
                String value = ((com.disney.wdpro.support.filter.w) entry.getValue()).getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                arrayList4.add(companion2.g(value));
            }
            String strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.toSet(arrayList4), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            StringBuilder sb = new StringBuilder();
            sb.append(category);
            if (strJoinToString$default.length() > 0) {
                sb.append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                sb.append(strJoinToString$default);
            }
            if (strJoinToString$default2.length() > 0) {
                sb.append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                sb.append(strJoinToString$default2);
            }
            return sb.toString();
        }

        @NotNull
        public final String h(@NotNull String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            List listSplit = new Regex("[^A-Za-z0-9]+").split(id, 0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt.joinToString$default(arrayList, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.b0
                public final Object invoke(Object obj2) {
                    return d0.Companion.i((String) obj2);
                }
            }, 30, (Object) null);
        }

        @NotNull
        public final String j(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
            List listSplit = new Regex("\\s+").split(value, 0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt.joinToString$default(arrayList, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.c0
                public final Object invoke(Object obj2) {
                    return d0.Companion.k((String) obj2);
                }
            }, 30, (Object) null);
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 FilterViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FilterViewModel\n*L\n1#1,328:1\n582#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        final /* synthetic */ String $currentGroupId$inlined;

        public b(String str) {
            this.$currentGroupId$inlined = str;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Boolean.valueOf(d0.this.t0((FeaturedFilter) t2, this.$currentGroupId$inlined)), Boolean.valueOf(d0.this.t0((FeaturedFilter) t, this.$currentGroupId$inlined)));
        }
    }

    @Inject
    public d0(@NotNull Context context, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.facilityui.manager.n nVar, @NotNull com.disney.wdpro.facilityui.manager.i iVar, @NotNull com.disney.wdpro.commons.utils.l lVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(nVar, "facilityUIManager");
        Intrinsics.checkNotNullParameter(iVar, "facetCategoryConfig");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.context = context;
        this.analyticsHelper = kVar;
        this.facilityUIManager = nVar;
        this.facetCategoryConfig = iVar;
        this.glueTextUtil = lVar;
        this.featuredFilters = CollectionsKt.emptyList();
        this.enableControls = new androidx.lifecycle.r0<>();
        ArrayList arrayListI = com.google.common.collect.n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.finderFilterGroupList = arrayListI;
        androidx.lifecycle.p0<Unit> p0Var = new androidx.lifecycle.p0<>();
        this.categoryFiltersRequest = p0Var;
        this.filterApplied = new com.disney.wdpro.commons.livedata.b<>();
        this.filterClosed = new com.disney.wdpro.commons.livedata.b<>();
        this.filterPopupOpenFilter = new com.disney.wdpro.commons.livedata.b<>();
        com.google.common.collect.m mVarM = com.google.common.collect.m.M();
        Intrinsics.checkNotNullExpressionValue(mVarM, "create(...)");
        this.selectedFilterItems = mVarM;
        this.selectionSnapshotAtOpen = SetsKt.emptySet();
        ArrayList arrayListI2 = com.google.common.collect.n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI2, "newArrayList(...)");
        this.nonCollapsibleGroups = arrayListI2;
        this.filterGroupList = androidx.lifecycle.q1.g(androidx.lifecycle.q1.i(p0Var, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.s
            public final Object invoke(Object obj) {
                return d0.C(this.a, (Unit) obj);
            }
        }), new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.t
            public final Object invoke(Object obj) {
                return d0.D(this.a, (com.disney.wdpro.commons.t) obj);
            }
        });
    }

    private final void B0(List<? extends com.disney.wdpro.support.filter.c> filterGroups) {
        List<? extends com.disney.wdpro.support.filter.c> list = filterGroups;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (ro.j.a.LOCATION == ((com.disney.wdpro.support.filter.c) obj).getCategory()) {
                arrayList.add(obj);
            }
        }
        Context context = this.context;
        FilterSelections.Companion companion = FilterSelections.INSTANCE;
        FilterSelections filterSelections = (FilterSelections) com.disney.wdpro.commons.utils.x.j(context, companion.a(), (String) null, companion.b());
        this.persistedSelections = filterSelections;
        if (filterSelections != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                List listQ1 = ((com.disney.wdpro.support.filter.c) it.next()).Q1();
                Intrinsics.checkNotNullExpressionValue(listQ1, "getFilterItems(...)");
                CollectionsKt.addAll(arrayList2, listQ1);
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                Boolean bool = filterSelections.f().get(((com.disney.wdpro.support.filter.w) obj2).getId());
                if (bool == null) {
                    bool = Boolean.FALSE;
                }
                if (bool.booleanValue()) {
                    arrayList3.add(obj2);
                }
            }
            this.selectedLocations = com.google.common.collect.v0.r(arrayList3);
            this.selectedFilterItems.clear();
            for (com.disney.wdpro.support.filter.c cVar : list) {
                List<com.disney.wdpro.support.filter.w> listQ2 = cVar.Q1();
                Intrinsics.checkNotNullExpressionValue(listQ2, "getFilterItems(...)");
                for (com.disney.wdpro.support.filter.w wVar : listQ2) {
                    if (wVar.getId() != null) {
                        Boolean bool2 = filterSelections.f().get(wVar.getId());
                        if (bool2 == null) {
                            bool2 = Boolean.FALSE;
                        }
                        if (!bool2.booleanValue()) {
                            Boolean bool3 = filterSelections.d().get(wVar.getId());
                            if (bool3 == null) {
                                bool3 = Boolean.FALSE;
                            }
                            if (!bool3.booleanValue()) {
                                Boolean bool4 = filterSelections.c().get(wVar.f2());
                                if (bool4 == null) {
                                    bool4 = Boolean.FALSE;
                                }
                                if (bool4.booleanValue()) {
                                }
                            }
                        }
                        this.selectedFilterItems.put(cVar, wVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 C(d0 d0Var, Unit unit) {
        return new com.disney.wdpro.commons.livedata.a(d0Var.facilityUIManager.o(d0Var.categoryListItem));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List D(d0 d0Var, com.disney.wdpro.commons.t tVar) {
        Intrinsics.checkNotNullParameter(tVar, "it");
        return d0Var.w0(tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D0(d0 d0Var, String str, com.disney.wdpro.support.filter.u uVar) {
        Intrinsics.checkNotNull(uVar);
        return P(d0Var, str, uVar, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final void H() {
        this.filterPopupOpenFilter.setValue((Object) null);
        this.selectionSnapshotAtOpen = SetsKt.emptySet();
    }

    public static /* synthetic */ void J(d0 d0Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        d0Var.I(z);
    }

    private final void J0(com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> selectedFilterItems) {
        this.selectedLocations = com.google.common.collect.v0.y();
        if (selectedFilterItems != null) {
            Map mapE = selectedFilterItems.e();
            Intrinsics.checkNotNullExpressionValue(mapE, "asMap(...)");
            for (Map.Entry entry : mapE.entrySet()) {
                if (((com.disney.wdpro.support.filter.u) entry.getKey()).getCategory() == ro.j.a.LOCATION) {
                    this.selectedLocations = com.google.common.collect.v0.r((Collection) entry.getValue());
                }
            }
        }
    }

    private final void K(com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> selectedFilterItems) {
        Q0(selectedFilterItems);
        CategoryListItem categoryListItem = this.categoryListItem;
        Intrinsics.checkNotNull(categoryListItem);
        com.google.common.collect.v0<com.disney.wdpro.support.filter.w> v0Var = this.selectedLocations;
        com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> r1Var = this.selectedFilterItems;
        ro.q qVarY = Y();
        String str = this.analyticsFinderViewType;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsFinderViewType");
            str = null;
        }
        FilterState fVar = new FilterState(categoryListItem, v0Var, r1Var, qVarY, str, this.isPersistentMode);
        if (this.isPersistentMode) {
            FilterSelections filterSelectionsM = M(this.finderFilterGroupList, this.selectedLocations, selectedFilterItems);
            Context context = this.context;
            FilterSelections.Companion companion = FilterSelections.INSTANCE;
            com.disney.wdpro.commons.utils.x.q(context, companion.a(), filterSelectionsM, companion.b());
        }
        this.filterApplied.setValue(fVar);
    }

    private final com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> L(com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> currentSelection) {
        com.google.common.collect.m mVarM = com.google.common.collect.m.M();
        Intrinsics.checkNotNullExpressionValue(mVarM, "create(...)");
        for (Map.Entry entry : currentSelection.a()) {
            if (!this.selectionSnapshotAtOpen.contains(TuplesKt.to(((com.disney.wdpro.support.filter.u) entry.getKey()).m1(), ((com.disney.wdpro.support.filter.w) entry.getValue()).getId()))) {
                mVarM.put(entry.getKey(), entry.getValue());
            }
        }
        return mVarM;
    }

    private final Set<Pair<String, String>> L0() {
        Collection collectionA = this.selectedFilterItems.a();
        Intrinsics.checkNotNullExpressionValue(collectionA, "entries(...)");
        Collection<Map.Entry> collection = collectionA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        for (Map.Entry entry : collection) {
            arrayList.add(TuplesKt.to(((com.disney.wdpro.support.filter.u) entry.getKey()).m1(), ((com.disney.wdpro.support.filter.w) entry.getValue()).getId()));
        }
        return CollectionsKt.toSet(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0078  */
    private final FilterSelections M(List<? extends com.disney.wdpro.support.filter.c> finderFilterGroupList, com.google.common.collect.v0<com.disney.wdpro.support.filter.w> selectedLocations, com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> selectedFilterItems) {
        Map map;
        HashSet hashSet;
        Map map2;
        Map<String, Boolean> mapD;
        Map<String, Boolean> mapF;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : finderFilterGroupList) {
            if (ro.j.a.LOCATION == ((com.disney.wdpro.support.filter.c) obj).getCategory()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.getFirst();
        FilterSelections filterSelections = this.persistedSelections;
        if (filterSelections == null || (mapF = filterSelections.f()) == null || (map = MapsKt.toMutableMap(mapF)) == null) {
            map = new HashMap();
        }
        if (selectedLocations != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedLocations, 10));
            Iterator it = selectedLocations.iterator();
            while (it.hasNext()) {
                arrayList3.add(((com.disney.wdpro.support.filter.w) it.next()).getId());
            }
            hashSet = CollectionsKt.toHashSet(arrayList3);
            if (hashSet == null) {
                hashSet = new HashSet();
            }
        } else {
            hashSet = new HashSet();
        }
        ArrayList<com.disney.wdpro.support.filter.w> arrayList4 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            List listQ1 = ((com.disney.wdpro.support.filter.c) it2.next()).Q1();
            Intrinsics.checkNotNullExpressionValue(listQ1, "getFilterItems(...)");
            CollectionsKt.addAll(arrayList4, listQ1);
        }
        for (com.disney.wdpro.support.filter.w wVar : arrayList4) {
            map.put(wVar.getId(), Boolean.valueOf(hashSet.contains(wVar.getId())));
        }
        List list2 = (List) pair.getSecond();
        Collection collectionValues = selectedFilterItems.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "values(...)");
        Collection collection = collectionValues;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        Iterator it3 = collection.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((com.disney.wdpro.support.filter.w) it3.next()).getId());
        }
        HashSet hashSet2 = CollectionsKt.toHashSet(arrayList5);
        FilterSelections filterSelections2 = this.persistedSelections;
        if (filterSelections2 == null || (mapD = filterSelections2.d()) == null || (map2 = MapsKt.toMutableMap(mapD)) == null) {
            map2 = new HashMap();
        }
        ArrayList<com.disney.wdpro.support.filter.w> arrayList6 = new ArrayList();
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            List listQ2 = ((com.disney.wdpro.support.filter.c) it4.next()).Q1();
            Intrinsics.checkNotNullExpressionValue(listQ2, "getFilterItems(...)");
            CollectionsKt.addAll(arrayList6, listQ2);
        }
        for (com.disney.wdpro.support.filter.w wVar2 : arrayList6) {
            if (wVar2.getId() != null) {
                map2.put(wVar2.getId(), Boolean.valueOf(hashSet2.contains(wVar2.getId())));
            }
        }
        return new FilterSelections(map, map2);
    }

    private final boolean M0(String filterId) {
        Object obj;
        Object next;
        List list = (List) this.filterGroupList.getValue();
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        loop0: while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            List listQ1 = ((com.disney.wdpro.support.filter.u) next).Q1();
            Intrinsics.checkNotNullExpressionValue(listQ1, "getFilterItems(...)");
            List list2 = listQ1;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((com.disney.wdpro.support.filter.w) it2.next()).getId(), filterId)) {
                        break loop0;
                    }
                }
            }
        }
        com.disney.wdpro.support.filter.u uVar = (com.disney.wdpro.support.filter.u) next;
        if (uVar == null) {
            return false;
        }
        List listQ2 = uVar.Q1();
        Intrinsics.checkNotNullExpressionValue(listQ2, "getFilterItems(...)");
        for (Object obj2 : listQ2) {
            if (Intrinsics.areEqual(((com.disney.wdpro.support.filter.w) obj2).getId(), filterId)) {
                obj = obj2;
                break;
            }
        }
        com.disney.wdpro.support.filter.w wVar = (com.disney.wdpro.support.filter.w) obj;
        if (wVar == null) {
            return false;
        }
        if (u0(filterId)) {
            this.selectedFilterItems.remove(uVar, wVar);
            return true;
        }
        this.selectedFilterItems.put(uVar, wVar);
        return true;
    }

    private final void N0(String filterId) {
        if (M0(filterId)) {
            K(this.selectedFilterItems);
            Q(filterId);
        }
    }

    private final void O0(String filterId) {
        if (P0(filterId)) {
            K(this.selectedFilterItems);
            Q(filterId);
        }
    }

    public static /* synthetic */ boolean P(d0 d0Var, String str, com.disney.wdpro.support.filter.u uVar, com.disney.wdpro.facilityui.manager.i iVar, int i, Object obj) {
        if ((i & 4) != 0) {
            iVar = d0Var.facetCategoryConfig;
        }
        return d0Var.N(str, uVar, iVar);
    }

    private final boolean P0(String filterId) {
        Object obj;
        Object next;
        List list = (List) this.filterGroupList.getValue();
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((com.disney.wdpro.support.filter.u) next).getCategory() != ro.j.a.LOCATION);
        com.disney.wdpro.support.filter.u uVar = (com.disney.wdpro.support.filter.u) next;
        if (uVar == null) {
            return false;
        }
        List listQ1 = uVar.Q1();
        Intrinsics.checkNotNullExpressionValue(listQ1, "getFilterItems(...)");
        for (Object obj2 : listQ1) {
            if (Intrinsics.areEqual(((com.disney.wdpro.support.filter.w) obj2).getId(), filterId)) {
                obj = obj2;
                break;
            }
        }
        com.disney.wdpro.support.filter.w wVar = (com.disney.wdpro.support.filter.w) obj;
        if (wVar == null) {
            return false;
        }
        if (v0(filterId)) {
            this.selectedFilterItems.remove(uVar, wVar);
            return true;
        }
        this.selectedFilterItems.put(uVar, wVar);
        return true;
    }

    private final void Q(String filterId) {
        S("Filter_Secondary", "Featured" + INSTANCE.h(filterId));
    }

    private final com.disney.wdpro.support.filter.u T(String filterGroupId) {
        Object next;
        Set setKeySet = this.selectedFilterItems.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            next = it.next();
            com.disney.wdpro.support.filter.u uVar = (com.disney.wdpro.support.filter.u) next;
            Intrinsics.checkNotNull(uVar);
            if (N(filterGroupId, uVar, this.facetCategoryConfig)) {
                return (com.disney.wdpro.support.filter.u) next;
            }
        }
        next = null;
        return (com.disney.wdpro.support.filter.u) next;
    }

    private final String U(FeaturedFilter entry) {
        Collection collection;
        boolean z = Intrinsics.areEqual(entry.getId(), "all-locations") || Intrinsics.areEqual(entry.getType(), "location");
        if (!Intrinsics.areEqual(entry.getType(), "facetGroup") && !z) {
            if (Intrinsics.areEqual(entry.getType(), "facet")) {
                Collection collectionValues = this.selectedFilterItems.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "values(...)");
                Collection collection2 = collectionValues;
                if (!collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((com.disney.wdpro.support.filter.w) it.next()).getId(), entry.getId())) {
                            Companion companion = INSTANCE;
                            String id = entry.getId();
                            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                            return companion.h(id);
                        }
                    }
                }
            }
            return null;
        }
        String id2 = z ? com.disney.wdpro.facilityui.model.finderfilter.e.LOCATIONS_GROUP : entry.getId();
        Intrinsics.checkNotNull(id2);
        com.disney.wdpro.support.filter.u uVarT = T(id2);
        if (uVarT == null || (collection = this.selectedFilterItems.get(uVarT)) == null || collection.isEmpty()) {
            return null;
        }
        Companion companion2 = INSTANCE;
        String strM1 = uVarT.m1();
        Intrinsics.checkNotNullExpressionValue(strM1, "getGroupTitle(...)");
        return companion2.h(strM1) + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + CollectionsKt.joinToString$default(collection, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.u
            public final Object invoke(Object obj) {
                return d0.V((com.disney.wdpro.support.filter.w) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence V(com.disney.wdpro.support.filter.w wVar) {
        Companion companion = INSTANCE;
        String value = wVar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return companion.j(value);
    }

    private final String X(String currentGroupId) {
        List listSortedWith = CollectionsKt.sortedWith(this.featuredFilters, new b(currentGroupId));
        ArrayList arrayList = new ArrayList();
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            String strU = U((FeaturedFilter) it.next());
            if (strU != null) {
                arrayList.add(strU);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ";", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (strJoinToString$default.length() <= 0) {
            return strJoinToString$default;
        }
        return "Featured" + strJoinToString$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(d0 d0Var) {
        d0Var.G0();
        d0Var.R("Filter_Reset");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(d0 d0Var) {
        d0Var.x0();
        Companion companion = INSTANCE;
        com.disney.wdpro.commons.utils.l lVar = d0Var.glueTextUtil;
        String string = d0Var.context.getString(com.disney.wdpro.facilityui.n2.more_filters);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        d0Var.S("Filter_Secondary", companion.h(lVar.c(string)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(d0 d0Var, FeaturedFilter featuredFilter) {
        d0Var.S("Filter_Secondary", "FeaturedLocations");
        d0Var.A0(featuredFilter.getMaxContractedRows());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(d0 d0Var, FeaturedFilter featuredFilter) {
        Companion companion = INSTANCE;
        String id = featuredFilter.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        d0Var.S("Filter_Secondary", "Featured" + companion.h(id));
        String id2 = featuredFilter.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        d0Var.z0(id2, featuredFilter.getMaxContractedRows());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(d0 d0Var, FeaturedFilter featuredFilter) {
        String id = featuredFilter.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        d0Var.O0(id);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(d0 d0Var, FeaturedFilter featuredFilter) {
        String id = featuredFilter.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        d0Var.N0(id);
        return Unit.INSTANCE;
    }

    private final List<com.disney.wdpro.support.filter.w> k0(String filterGroupId) {
        Collection collection;
        com.disney.wdpro.support.filter.u uVarT = T(filterGroupId);
        if (uVarT == null || (collection = this.selectedFilterItems.get(uVarT)) == null) {
            return null;
        }
        return CollectionsKt.toList(collection);
    }

    private final String m0() {
        Integer num = this.sheetState;
        if (num != null) {
            return ao.f.INSTANCE.b(num == null || num.intValue() != 5);
        }
        String str = this.analyticsFinderViewType;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsFinderViewType");
        return null;
    }

    private final String p0(FeaturedFilter filter) {
        String text;
        TextDTO title = filter.getTitle();
        return (title == null || (text = title.getText()) == null) ? "" : text;
    }

    private final boolean q0(FeaturedFilter filter) {
        String text;
        return (filter.getTitle() == null || (text = filter.getTitle().getText()) == null || StringsKt.isBlank(text)) ? false : true;
    }

    private final void s0(com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> selectedFilterItems) {
        if (selectedFilterItems.isEmpty()) {
            selectedFilterItems = com.google.common.collect.m.M();
            Intrinsics.checkNotNullExpressionValue(selectedFilterItems, "create(...)");
        }
        this.selectedFilterItems = selectedFilterItems;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean t0(FeaturedFilter entry, String currentGroupId) {
        if (currentGroupId == null) {
            return false;
        }
        return com.disney.wdpro.facilityui.model.finderfilter.e.INSTANCE.c(currentGroupId) ? Intrinsics.areEqual(entry.getId(), "all-locations") || Intrinsics.areEqual(entry.getType(), "location") : Intrinsics.areEqual(entry.getId(), currentGroupId);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002e A[RETURN] */
    private final boolean u0(String filterId) {
        Collection collectionValues = this.selectedFilterItems.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "values(...)");
        for (Object obj : collectionValues) {
            if (Intrinsics.areEqual(filterId, ((com.disney.wdpro.support.filter.w) obj).getId())) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    private final boolean v0(String filterId) {
        com.google.common.collect.v0<com.disney.wdpro.support.filter.w> v0Var = this.selectedLocations;
        if (v0Var == null || v0Var.isEmpty()) {
            return false;
        }
        Iterator it = v0Var.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((com.disney.wdpro.support.filter.w) it.next()).getId(), filterId)) {
                return true;
            }
        }
        return false;
    }

    private final List<com.disney.wdpro.support.filter.u> w0(com.disney.wdpro.commons.t<FiltersQueryEvent> event) {
        if (!event.isSuccess()) {
            this.enableControls.setValue(Boolean.FALSE);
            return CollectionsKt.emptyList();
        }
        ArrayList arrayListI = com.google.common.collect.n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.finderFilterGroupList = arrayListI;
        List<com.disney.wdpro.support.filter.c> listB = ((FiltersQueryEvent) event.getPayload()).b();
        this.nonCollapsibleGroups = ((FiltersQueryEvent) event.getPayload()).c();
        Iterator<com.disney.wdpro.support.filter.c> it = listB.iterator();
        while (it.hasNext()) {
            this.finderFilterGroupList.add(it.next());
        }
        if (this.isPersistentMode) {
            B0(this.finderFilterGroupList);
        }
        ArrayList arrayList = new ArrayList();
        List<com.disney.wdpro.support.filter.c> list = this.finderFilterGroupList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Boolean.valueOf(arrayList.add((com.disney.wdpro.support.filter.c) it2.next())));
        }
        this.enableControls.setValue(Boolean.valueOf(!this.finderFilterGroupList.isEmpty()));
        this.featuredFilters = ((FiltersQueryEvent) event.getPayload()).a();
        return arrayList;
    }

    public final void A0(@Nullable Integer maxContractedRows) {
        this.maxContractedRows = maxContractedRows;
        this.selectionSnapshotAtOpen = L0();
        this.filterPopupOpenFilter.setValue(com.disney.wdpro.facilityui.model.finderfilter.e.LOCATIONS_GROUP);
    }

    @NotNull
    public final com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> C0(@NotNull final String groupId, @NotNull com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> filterItems) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(filterItems, "filterItems");
        com.google.common.collect.v1 v1VarB = filterItems.b();
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.p
            public final Object invoke(Object obj) {
                return Boolean.valueOf(d0.D0(this.a, groupId, (com.disney.wdpro.support.filter.u) obj));
            }
        };
        v1VarB.removeIf(new Predicate() { // from class: com.disney.wdpro.facilityui.viewmodels.r
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return d0.E0(function1, obj);
            }
        });
        return filterItems;
    }

    public final void F(@NotNull com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> selectedFilterItems) {
        Intrinsics.checkNotNullParameter(selectedFilterItems, "selectedFilterItems");
        com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> r1VarL = L(selectedFilterItems);
        K(selectedFilterItems);
        String str = (String) this.filterPopupOpenFilter.getValue();
        S("Filter_Apply", com.disney.wdpro.facilityui.model.finderfilter.e.INSTANCE.b(str) ? X(str) : INSTANCE.d(r1VarL, false));
        H();
    }

    public final void F0() {
        this.categoryFiltersRequest.setValue(Unit.INSTANCE);
    }

    public final void G() {
        if (!com.disney.wdpro.facilityui.model.finderfilter.e.INSTANCE.d((String) this.filterPopupOpenFilter.getValue())) {
            F(this.selectedFilterItems);
        } else {
            K(this.selectedFilterItems);
            H();
        }
    }

    public final void G0() {
        com.google.common.collect.m mVarM = com.google.common.collect.m.M();
        Intrinsics.checkNotNullExpressionValue(mVarM, "create(...)");
        K(mVarM);
        H();
    }

    public final void H0(@NotNull FilterState filterState, @NotNull com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> selectedFilterItems) {
        Intrinsics.checkNotNullParameter(filterState, "filterState");
        Intrinsics.checkNotNullParameter(selectedFilterItems, "selectedFilterItems");
        this.categoryListItem = filterState.getCategoryListItem();
        this.analyticsFinderViewType = filterState.getAnalyticsFinderViewType();
        J0(selectedFilterItems);
        s0(selectedFilterItems);
    }

    public final void I(boolean sendAnalytics) {
        this.filterClosed.setValue(Unit.INSTANCE);
        if (sendAnalytics) {
            R("Filter_Cancel");
        }
        H();
    }

    public final void K0(@Nullable Integer num) {
        this.sheetState = num;
    }

    public final boolean N(@NotNull String filterGroupId, @NotNull com.disney.wdpro.support.filter.u group, @NotNull com.disney.wdpro.facilityui.manager.i facetCategoryConfig) {
        Intrinsics.checkNotNullParameter(filterGroupId, "filterGroupId");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(facetCategoryConfig, "facetCategoryConfig");
        com.disney.wdpro.support.filter.e category = group.getCategory();
        if (category instanceof FinderFilterCategory) {
            return Intrinsics.areEqual(((FinderFilterCategory) category).getCategoryId(), filterGroupId);
        }
        if (category instanceof ro.j.a) {
            if (com.disney.wdpro.facilityui.model.finderfilter.e.INSTANCE.c(filterGroupId)) {
                return category == ro.j.a.LOCATION;
            }
            if (category == facetCategoryConfig.f(filterGroupId)) {
                return true;
            }
        }
        return false;
    }

    public final void Q0(@Nullable com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> selectedFilterItems) {
        J0(selectedFilterItems);
        if (selectedFilterItems != null && selectedFilterItems.size() > 0) {
            this.selectedFilterItems = selectedFilterItems;
            return;
        }
        com.google.common.collect.m mVarM = com.google.common.collect.m.M();
        Intrinsics.checkNotNullExpressionValue(mVarM, "create(...)");
        this.selectedFilterItems = mVarM;
    }

    public final void R(@NotNull String action) {
        String name;
        String strF;
        String name2;
        Intrinsics.checkNotNullParameter(action, "action");
        Map.Entry<String, String> entryA = ao.f.INSTANCE.a();
        String str = "";
        if (Intrinsics.areEqual(action, "Filter_Category")) {
            CategoryListItem categoryListItem = this.categoryListItem;
            if (categoryListItem == null || (strF = categoryListItem.getName()) == null) {
                strF = "";
            }
        } else {
            Companion companion = INSTANCE;
            com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> r1Var = this.selectedFilterItems;
            CategoryListItem categoryListItem2 = this.categoryListItem;
            if (categoryListItem2 == null || (name = categoryListItem2.getName()) == null) {
                name = "";
            }
            strF = companion.f(r1Var, name);
        }
        Pair pair = TuplesKt.to(entryA.getKey(), entryA.getValue());
        CategoryListItem categoryListItem3 = this.categoryListItem;
        if (categoryListItem3 != null && (name2 = categoryListItem3.getName()) != null) {
            str = name2;
        }
        Map mapMapOf = MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("entity.type", str), TuplesKt.to("view.type", m0()), TuplesKt.to("s.list2", strF)});
        Objects.toString(mapMapOf);
        this.analyticsHelper.b(action, mapMapOf);
    }

    public final void S(@NotNull String action, @NotNull String overrideFilterList) {
        String name;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(overrideFilterList, "overrideFilterList");
        Map.Entry<String, String> entryA = ao.f.INSTANCE.a();
        Pair pair = TuplesKt.to(entryA.getKey(), entryA.getValue());
        CategoryListItem categoryListItem = this.categoryListItem;
        if (categoryListItem == null || (name = categoryListItem.getName()) == null) {
            name = "";
        }
        Map mapMapOf = MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("entity.type", name), TuplesKt.to("view.type", m0()), TuplesKt.to("s.list2", overrideFilterList)});
        Objects.toString(mapMapOf);
        this.analyticsHelper.b(action, mapMapOf);
    }

    @NotNull
    public final androidx.lifecycle.m0<Boolean> W() {
        return this.enableControls;
    }

    @NotNull
    public final ro.q Y() {
        lo.c cVar = new lo.c(j0(), true);
        ro.q qVarH = new ro.q.a().i(cVar.e()).j(cVar.c()).l(cVar.f()).h();
        Intrinsics.checkNotNullExpressionValue(qVarH, "build(...)");
        return qVarH;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<FilterState> Z() {
        return this.filterApplied;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x022c  */
    /* JADX WARN: Code duplicated, block: B:75:0x015f  */
    @NotNull
    public final List<FilterButtonState> a0() {
        FilterButtonState filterButtonState;
        int i;
        int i2;
        String str;
        String accessibility;
        String str2;
        com.disney.wdpro.support.filter.w wVar;
        String accessibility2;
        com.disney.wdpro.support.filter.w wVar2;
        String value;
        String text;
        String str3;
        String accessibility3;
        String str4;
        com.disney.wdpro.support.filter.w wVar3;
        String accessibility4;
        com.disney.wdpro.support.filter.w wVar4;
        String value2;
        String text2;
        if (this.featuredFilters.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<FeaturedFilter> list = this.featuredFilters;
        ArrayList arrayList = new ArrayList();
        for (final FeaturedFilter featuredFilter : list) {
            String strP0 = p0(featuredFilter);
            if (Intrinsics.areEqual(featuredFilter.getId(), "reset-all") && q0(featuredFilter)) {
                String accessibility5 = featuredFilter.getTitle().getAccessibility();
                filterButtonState = new FilterButtonState(strP0, accessibility5 == null ? strP0 : accessibility5, 0, 2, new Function0() { // from class: com.disney.wdpro.facilityui.viewmodels.v
                    public final Object invoke() {
                        return d0.b0(this.a);
                    }
                });
            } else if (Intrinsics.areEqual(featuredFilter.getId(), "all-filters")) {
                String hexCharacter = featuredFilter.getIcon().getHexCharacter();
                Intrinsics.checkNotNull(hexCharacter);
                String accessibility6 = featuredFilter.getIcon().getAccessibility();
                if (accessibility6 == null) {
                    accessibility6 = this.context.getString(com.disney.wdpro.facilityui.n2.fast_all_filters);
                    Intrinsics.checkNotNullExpressionValue(accessibility6, "getString(...)");
                }
                String str5 = accessibility6;
                int size = this.selectedFilterItems.size();
                com.google.common.collect.v0<com.disney.wdpro.support.filter.w> v0Var = this.selectedLocations;
                filterButtonState = new FilterButtonState(hexCharacter, str5, size + (v0Var != null ? v0Var.size() : 0), 0, new Function0() { // from class: com.disney.wdpro.facilityui.viewmodels.w
                    public final Object invoke() {
                        return d0.c0(this.a);
                    }
                });
            } else if (Intrinsics.areEqual(featuredFilter.getId(), "all-locations") && q0(featuredFilter)) {
                com.google.common.collect.v0<com.disney.wdpro.support.filter.w> v0Var2 = this.selectedLocations;
                int size2 = v0Var2 != null ? v0Var2.size() : 0;
                if (size2 == 0) {
                    str3 = strP0;
                } else {
                    if (size2 != 1) {
                        TextDTO subtitle = featuredFilter.getSubtitle();
                        if (subtitle != null && (text2 = subtitle.getText()) != null) {
                            strP0 = text2;
                        }
                        strP0 = strP0 + " (" + size2 + ")";
                    } else {
                        com.google.common.collect.v0<com.disney.wdpro.support.filter.w> v0Var3 = this.selectedLocations;
                        if (v0Var3 != null && (wVar4 = (com.disney.wdpro.support.filter.w) v0Var3.get(0)) != null && (value2 = wVar4.getValue()) != null) {
                            str3 = value2;
                        }
                    }
                    str3 = strP0;
                }
                if (size2 != 0) {
                    if (size2 != 1) {
                        TextDTO subtitle2 = featuredFilter.getSubtitle();
                        if ((subtitle2 == null || (accessibility4 = subtitle2.getAccessibility()) == null) && (accessibility4 = featuredFilter.getTitle().getAccessibility()) == null) {
                            accessibility4 = str3;
                        }
                        accessibility3 = accessibility4 + " (" + size2 + ")";
                    } else {
                        com.google.common.collect.v0<com.disney.wdpro.support.filter.w> v0Var4 = this.selectedLocations;
                        if ((v0Var4 == null || (wVar3 = (com.disney.wdpro.support.filter.w) v0Var4.get(0)) == null || (accessibility3 = wVar3.getValue()) == null) && (accessibility3 = featuredFilter.getTitle().getAccessibility()) == null) {
                            str4 = str3;
                        }
                    }
                    str4 = accessibility3;
                } else {
                    accessibility3 = featuredFilter.getTitle().getAccessibility();
                    if (accessibility3 == null) {
                        str4 = str3;
                    } else {
                        str4 = accessibility3;
                    }
                }
                filterButtonState = new FilterButtonState(str3, str4, size2, 0, new Function0() { // from class: com.disney.wdpro.facilityui.viewmodels.x
                    public final Object invoke() {
                        return d0.d0(this.a, featuredFilter);
                    }
                }, 8, null);
            } else if (Intrinsics.areEqual(featuredFilter.getType(), "facetGroup") && q0(featuredFilter)) {
                String id = featuredFilter.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                List<com.disney.wdpro.support.filter.w> listK0 = k0(id);
                int size3 = listK0 != null ? listK0.size() : 0;
                if (size3 == 0) {
                    str = strP0;
                } else {
                    if (size3 != 1) {
                        TextDTO subtitle3 = featuredFilter.getSubtitle();
                        if (subtitle3 != null && (text = subtitle3.getText()) != null) {
                            strP0 = text;
                        }
                        strP0 = strP0 + " (" + size3 + ")";
                    } else if (listK0 != null && (wVar2 = listK0.get(0)) != null && (value = wVar2.getValue()) != null) {
                        str = value;
                    }
                    str = strP0;
                }
                if (size3 != 0) {
                    if (size3 != 1) {
                        TextDTO subtitle4 = featuredFilter.getSubtitle();
                        if ((subtitle4 == null || (accessibility2 = subtitle4.getAccessibility()) == null) && (accessibility2 = featuredFilter.getTitle().getAccessibility()) == null) {
                            accessibility2 = str;
                        }
                        accessibility = accessibility2 + " (" + size3 + ")";
                    } else if ((listK0 == null || (wVar = listK0.get(0)) == null || (accessibility = wVar.getValue()) == null) && (accessibility = featuredFilter.getTitle().getAccessibility()) == null) {
                        str2 = str;
                    }
                    str2 = accessibility;
                } else {
                    accessibility = featuredFilter.getTitle().getAccessibility();
                    if (accessibility == null) {
                        str2 = str;
                    } else {
                        str2 = accessibility;
                    }
                }
                filterButtonState = new FilterButtonState(str, str2, size3, 0, new Function0() { // from class: com.disney.wdpro.facilityui.viewmodels.y
                    public final Object invoke() {
                        return d0.e0(this.a, featuredFilter);
                    }
                }, 8, null);
            } else if (Intrinsics.areEqual(featuredFilter.getType(), "location") && q0(featuredFilter)) {
                String accessibility7 = featuredFilter.getTitle().getAccessibility();
                if (accessibility7 == null) {
                    accessibility7 = strP0;
                }
                com.google.common.collect.v0<com.disney.wdpro.support.filter.w> v0Var5 = this.selectedLocations;
                if (v0Var5 != null && !v0Var5.isEmpty()) {
                    Iterator it = v0Var5.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i2 = 0;
                            break;
                        }
                        if (Intrinsics.areEqual(((com.disney.wdpro.support.filter.w) it.next()).getId(), featuredFilter.getId())) {
                            i2 = 1;
                            break;
                        }
                    }
                } else {
                    i2 = 0;
                    break;
                }
                filterButtonState = new FilterButtonState(strP0, accessibility7, i2, 3, new Function0() { // from class: com.disney.wdpro.facilityui.viewmodels.z
                    public final Object invoke() {
                        return d0.f0(this.a, featuredFilter);
                    }
                });
            } else if (Intrinsics.areEqual(featuredFilter.getType(), "facet") && q0(featuredFilter)) {
                String accessibility8 = featuredFilter.getTitle().getAccessibility();
                if (accessibility8 == null) {
                    accessibility8 = strP0;
                }
                Collection collectionValues = this.selectedFilterItems.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "values(...)");
                Collection collection = collectionValues;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            i = 0;
                            break;
                        }
                        if (Intrinsics.areEqual(((com.disney.wdpro.support.filter.w) it2.next()).getId(), featuredFilter.getId())) {
                            i = 1;
                            break;
                        }
                    }
                } else {
                    i = 0;
                    break;
                }
                filterButtonState = new FilterButtonState(strP0, accessibility8, i, 3, new Function0() { // from class: com.disney.wdpro.facilityui.viewmodels.q
                    public final Object invoke() {
                        return d0.g0(this.a, featuredFilter);
                    }
                });
            } else {
                filterButtonState = null;
            }
            if (filterButtonState != null) {
                arrayList.add(filterButtonState);
            }
        }
        return arrayList;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<Unit> h0() {
        return this.filterClosed;
    }

    @NotNull
    public final androidx.lifecycle.m0<List<com.disney.wdpro.support.filter.u>> i0() {
        return this.filterGroupList;
    }

    @NotNull
    public final com.google.common.collect.r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> j0() {
        return this.selectedFilterItems;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<String> l0() {
        return this.filterPopupOpenFilter;
    }

    @Nullable
    /* JADX INFO: renamed from: n0, reason: from getter */
    public final Integer getMaxContractedRows() {
        return this.maxContractedRows;
    }

    @NotNull
    public final List<String> o0() {
        return this.nonCollapsibleGroups;
    }

    public final void r0(@NotNull FilterState filterState) {
        Intrinsics.checkNotNullParameter(filterState, "filterState");
        CategoryListItem categoryListItem = this.categoryListItem;
        boolean z = (categoryListItem == null || Intrinsics.areEqual(categoryListItem, filterState.getCategoryListItem())) ? false : true;
        this.categoryListItem = filterState.getCategoryListItem();
        this.selectedLocations = filterState.e();
        com.google.common.collect.m mVarD = filterState.d();
        if (mVarD == null) {
            mVarD = com.google.common.collect.m.M();
            Intrinsics.checkNotNullExpressionValue(mVarD, "create(...)");
        }
        this.selectedFilterItems = mVarD;
        this.analyticsFinderViewType = filterState.getAnalyticsFinderViewType();
        this.isPersistentMode = filterState.getIsPersistentMode();
        if (z) {
            R("Filter_Category");
        }
    }

    public final void x0() {
        this.maxContractedRows = null;
        this.selectionSnapshotAtOpen = L0();
        this.filterPopupOpenFilter.setValue(com.disney.wdpro.facilityui.model.finderfilter.e.GENERAL_DRAWER);
    }

    public final void y0() {
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        Map.Entry<String, String> entryA = ao.f.INSTANCE.a();
        CategoryListItem categoryListItem = this.categoryListItem;
        kVar.i("content/finder/filter", (String) null, new Map.Entry[]{entryA, com.google.common.collect.q1.m("entity.type", categoryListItem != null ? categoryListItem.getName() : null)});
    }

    public final void z0(@NotNull String filterGroupId, @Nullable Integer maxContractedRows) {
        Intrinsics.checkNotNullParameter(filterGroupId, "filterGroupId");
        this.maxContractedRows = maxContractedRows;
        this.selectionSnapshotAtOpen = L0();
        this.filterPopupOpenFilter.setValue(filterGroupId);
    }
}
