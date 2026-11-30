package co;

import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.r0;
import com.disney.wdpro.facilityui.fragments.finder.GenericFacilityTypeUIModel;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.collect.w0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001Bí\u0004\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\b\u0002\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b0\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\r\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0005\u0012\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\r0\u0005\u0012\u001a\b\u0002\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001b0\u001d0\u0005\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u0002\u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0002\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#\u0012\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020&0#\u0012\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\"\b\u0002\u0010)\u001a\u001c\u0012\u0018\u0012\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\r\u0012\u0004\u0012\u00020\u00110\b0\u0005\u0012\u0014\b\u0002\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\r0\u0005\u0012\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010,\u0012\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010.\u0012\u0016\b\u0002\u00100\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010.0\u0002\u0012\u0014\b\u0002\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0.0\u0002\u0012\u0016\b\u0002\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\r0\u0005\u0012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0002\u0012\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0#\u0012\b\b\u0002\u00107\u001a\u00020\u0011\u0012\b\b\u0002\u00108\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u0002\u0012\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u0005¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00032\b\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\bA\u0010BR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010C\u001a\u0004\bD\u0010ER\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010F\u001a\u0004\bG\u0010HR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010C\u001a\u0004\bI\u0010ER-\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b0\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010F\u001a\u0004\bJ\u0010HR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010F\u001a\u0004\bK\u0010HR(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010L\u001a\u0004\bQ\u0010N\"\u0004\bR\u0010PR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010C\u001a\u0004\bS\u0010ER$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010F\u001a\u0004\bY\u0010HR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010F\u001a\u0004\bZ\u0010HR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010C\u001a\u0004\b[\u0010ER\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010F\u001a\u0004\b\\\u0010HR#\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\r0\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010F\u001a\u0004\b]\u0010HR)\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001b0\u001d0\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010F\u001a\u0004\b^\u0010HR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u00028\u0006¢\u0006\f\n\u0004\b \u0010C\u001a\u0004\b_\u0010ER\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010C\u001a\u0004\b`\u0010ER\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006¢\u0006\f\n\u0004\b%\u0010a\u001a\u0004\bb\u0010cR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020&0#8\u0006¢\u0006\f\n\u0004\b'\u0010a\u001a\u0004\bd\u0010cR\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0006¢\u0006\f\n\u0004\b(\u0010C\u001a\u0004\be\u0010ER1\u0010)\u001a\u001c\u0012\u0018\u0012\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\r\u0012\u0004\u0012\u00020\u00110\b0\u00058\u0006¢\u0006\f\n\u0004\b)\u0010F\u001a\u0004\bf\u0010HR#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\r0\u00058\u0006¢\u0006\f\n\u0004\b+\u0010F\u001a\u0004\bg\u0010HR*\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR*\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010L\u001a\u0004\bm\u0010N\"\u0004\bn\u0010PR%\u00100\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010.0\u00028\u0006¢\u0006\f\n\u0004\b0\u0010C\u001a\u0004\bo\u0010ER#\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0.0\u00028\u0006¢\u0006\f\n\u0004\b1\u0010C\u001a\u0004\bp\u0010ER%\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\r0\u00058\u0006¢\u0006\f\n\u0004\b2\u0010F\u001a\u0004\bq\u0010HR\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0006¢\u0006\f\n\u0004\b3\u0010C\u001a\u0004\br\u0010ER\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00028\u0006¢\u0006\f\n\u0004\b5\u0010C\u001a\u0004\bs\u0010ER\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0#8\u0006¢\u0006\f\n\u0004\b6\u0010a\u001a\u0004\bt\u0010cR\"\u00107\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\"\u00108\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010u\u001a\u0004\bz\u0010w\"\u0004\b{\u0010yR\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u00028\u0006¢\u0006\f\n\u0004\b:\u0010C\u001a\u0004\b|\u0010ER\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u00058\u0006¢\u0006\f\n\u0004\b<\u0010F\u001a\u0004\b}\u0010HR\u001c\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010CR$\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0084\u0001"}, d2 = {"Lco/p;", "", "Landroidx/lifecycle/r0;", "", "refreshCategoriesTrigger", "Landroidx/lifecycle/p0;", "refreshDataTrigger", "headerUpdated", "Lkotlin/Pair;", "Lco/b;", "Lro/q;", "selectedCategoryIdWithFilter", "currentCategory", "", "categories", "Lcom/disney/wdpro/facilityui/fragments/finder/x;", "facilityTypeList", "", "showCategorySelector", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "currentFilterState", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "", "filterCountUpdate", "guestOnProperty", "Lco/j;", "listData", "Lco/o;", "mapData", "Lcom/google/common/collect/w0;", "Lcom/disney/wdpro/commons/utils/p;", "groupedMapItems", "bottomSheetState", "", "bottomSheetSlide", "Lcom/disney/wdpro/commons/livedata/b;", "Ljava/lang/Void;", "scrollToTop", "Lco/k;", "selectedListItem", "showListLoader", "boundsData", "Lcom/disney/wdpro/commons/utils/q;", "filterLocationsBounds", "Lpo/c;", "selectedClusterItem", "", "nearbyMapItems", "clusterData", "pinStackDialogData", "timeTravelNeeded", "showListToggle", "Lco/g;", "loadingState", "infoWindowSelected", "isTrackedAnalyticsState", "cleanMapPinCacheBeforeUpdate", "Lmo/a;", "mapBubbleCTAStyle", "", "mapType", "<init>", "(Landroidx/lifecycle/r0;Landroidx/lifecycle/p0;Landroidx/lifecycle/r0;Landroidx/lifecycle/p0;Landroidx/lifecycle/p0;Ljava/util/List;Ljava/util/List;Landroidx/lifecycle/r0;Lcom/disney/wdpro/facilityui/model/finderfilter/f;Landroidx/lifecycle/p0;Landroidx/lifecycle/p0;Landroidx/lifecycle/r0;Landroidx/lifecycle/p0;Landroidx/lifecycle/p0;Landroidx/lifecycle/p0;Landroidx/lifecycle/r0;Landroidx/lifecycle/r0;Lcom/disney/wdpro/commons/livedata/b;Lcom/disney/wdpro/commons/livedata/b;Landroidx/lifecycle/r0;Landroidx/lifecycle/p0;Landroidx/lifecycle/p0;Lpo/c;Ljava/util/List;Landroidx/lifecycle/r0;Landroidx/lifecycle/r0;Landroidx/lifecycle/p0;Landroidx/lifecycle/r0;Landroidx/lifecycle/r0;Lcom/disney/wdpro/commons/livedata/b;ZZLandroidx/lifecycle/r0;Landroidx/lifecycle/p0;)V", "Lco/f;", "headerModel", "N", "(Lco/f;)V", "Landroidx/lifecycle/r0;", "y", "()Landroidx/lifecycle/r0;", "Landroidx/lifecycle/p0;", "z", "()Landroidx/lifecycle/p0;", TtmlNode.TAG_P, "B", "g", "Ljava/util/List;", "d", "()Ljava/util/List;", "J", "(Ljava/util/List;)V", "j", "M", "E", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "h", "()Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "L", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;)V", "i", "k", "n", "r", "u", "m", "b", "a", "Lcom/disney/wdpro/commons/livedata/b;", "A", "()Lcom/disney/wdpro/commons/livedata/b;", "D", "F", "c", "l", "Lpo/c;", "C", "()Lpo/c;", "P", "(Lpo/c;)V", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "O", "f", "x", "H", "G", "s", "q", "Z", "I", "()Z", "Q", "(Z)V", "e", "K", "t", "v", "_header", "Landroidx/lifecycle/m0;", "header", "Landroidx/lifecycle/m0;", "o", "()Landroidx/lifecycle/m0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapViewData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapViewData.kt\ncom/disney/wdpro/facilityui/datasources/dtos/MapViewData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class p {

    @NotNull
    private final r0<HeaderModel> _header;

    @NotNull
    private final r0<Float> bottomSheetSlide;

    @NotNull
    private final r0<Integer> bottomSheetState;

    @NotNull
    private final p0<Pair<List<com.disney.wdpro.commons.utils.p>, Boolean>> boundsData;

    @NotNull
    private List<CategoryItem> categories;
    private boolean cleanMapPinCacheBeforeUpdate;

    @NotNull
    private final r0<List<MapPinModel>> clusterData;

    @NotNull
    private final p0<CategoryItem> currentCategory;

    @Nullable
    private FilterState currentFilterState;

    @NotNull
    private final p0<ro.q> facilityFilter;

    @NotNull
    private List<GenericFacilityTypeUIModel> facilityTypeList;

    @NotNull
    private final p0<Integer> filterCountUpdate;

    @NotNull
    private final p0<List<com.disney.wdpro.commons.utils.q>> filterLocationsBounds;

    @NotNull
    private final p0<w0<com.disney.wdpro.commons.utils.p, MapPinModel>> groupedMapItems;

    @NotNull
    private final r0<Boolean> guestOnProperty;

    @NotNull
    private final m0<HeaderModel> header;

    @NotNull
    private final r0<Unit> headerUpdated;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MapPinModel> infoWindowSelected;
    private boolean isTrackedAnalyticsState;

    @NotNull
    private final p0<MapListData> listData;

    @NotNull
    private final r0<LoadingState> loadingState;

    @NotNull
    private final r0<mo.a> mapBubbleCTAStyle;

    @NotNull
    private final p0<List<MapPinModel>> mapData;

    @NotNull
    private final p0<String> mapType;

    @Nullable
    private List<MapPinModel> nearbyMapItems;

    @NotNull
    private final r0<List<MapPinModel>> pinStackDialogData;

    @NotNull
    private final r0<Unit> refreshCategoriesTrigger;

    @NotNull
    private final p0<Unit> refreshDataTrigger;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Void> scrollToTop;

    @NotNull
    private final p0<Pair<CategoryItem, ro.q>> selectedCategoryIdWithFilter;

    @Nullable
    private po.c<MapPinModel> selectedClusterItem;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<k> selectedListItem;

    @NotNull
    private final r0<Boolean> showCategorySelector;

    @NotNull
    private final r0<Boolean> showListLoader;

    @NotNull
    private final r0<Boolean> showListToggle;

    @NotNull
    private final p0<List<MapPinModel>> timeTravelNeeded;

    public p(@NotNull r0<Unit> r0Var, @NotNull p0<Unit> p0Var, @NotNull r0<Unit> r0Var2, @NotNull p0<Pair<CategoryItem, ro.q>> p0Var2, @NotNull p0<CategoryItem> p0Var3, @NotNull List<CategoryItem> list, @NotNull List<GenericFacilityTypeUIModel> list2, @NotNull r0<Boolean> r0Var3, @Nullable FilterState filterState, @NotNull p0<ro.q> p0Var4, @NotNull p0<Integer> p0Var5, @NotNull r0<Boolean> r0Var4, @NotNull p0<MapListData> p0Var6, @NotNull p0<List<MapPinModel>> p0Var7, @NotNull p0<w0<com.disney.wdpro.commons.utils.p, MapPinModel>> p0Var8, @NotNull r0<Integer> r0Var5, @NotNull r0<Float> r0Var6, @NotNull com.disney.wdpro.commons.livedata.b<Void> bVar, @NotNull com.disney.wdpro.commons.livedata.b<k> bVar2, @NotNull r0<Boolean> r0Var7, @NotNull p0<Pair<List<com.disney.wdpro.commons.utils.p>, Boolean>> p0Var9, @NotNull p0<List<com.disney.wdpro.commons.utils.q>> p0Var10, @Nullable po.c<MapPinModel> cVar, @Nullable List<MapPinModel> list3, @NotNull r0<List<MapPinModel>> r0Var8, @NotNull r0<List<MapPinModel>> r0Var9, @NotNull p0<List<MapPinModel>> p0Var11, @NotNull r0<Boolean> r0Var10, @NotNull r0<LoadingState> r0Var11, @NotNull com.disney.wdpro.commons.livedata.b<MapPinModel> bVar3, boolean z, boolean z2, @NotNull r0<mo.a> r0Var12, @NotNull p0<String> p0Var12) {
        Intrinsics.checkNotNullParameter(r0Var, "refreshCategoriesTrigger");
        Intrinsics.checkNotNullParameter(p0Var, "refreshDataTrigger");
        Intrinsics.checkNotNullParameter(r0Var2, "headerUpdated");
        Intrinsics.checkNotNullParameter(p0Var2, "selectedCategoryIdWithFilter");
        Intrinsics.checkNotNullParameter(p0Var3, "currentCategory");
        Intrinsics.checkNotNullParameter(list, "categories");
        Intrinsics.checkNotNullParameter(list2, "facilityTypeList");
        Intrinsics.checkNotNullParameter(r0Var3, "showCategorySelector");
        Intrinsics.checkNotNullParameter(p0Var4, com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER);
        Intrinsics.checkNotNullParameter(p0Var5, "filterCountUpdate");
        Intrinsics.checkNotNullParameter(r0Var4, "guestOnProperty");
        Intrinsics.checkNotNullParameter(p0Var6, "listData");
        Intrinsics.checkNotNullParameter(p0Var7, "mapData");
        Intrinsics.checkNotNullParameter(p0Var8, "groupedMapItems");
        Intrinsics.checkNotNullParameter(r0Var5, "bottomSheetState");
        Intrinsics.checkNotNullParameter(r0Var6, "bottomSheetSlide");
        Intrinsics.checkNotNullParameter(bVar, "scrollToTop");
        Intrinsics.checkNotNullParameter(bVar2, "selectedListItem");
        Intrinsics.checkNotNullParameter(r0Var7, "showListLoader");
        Intrinsics.checkNotNullParameter(p0Var9, "boundsData");
        Intrinsics.checkNotNullParameter(p0Var10, "filterLocationsBounds");
        Intrinsics.checkNotNullParameter(r0Var8, "clusterData");
        Intrinsics.checkNotNullParameter(r0Var9, "pinStackDialogData");
        Intrinsics.checkNotNullParameter(p0Var11, "timeTravelNeeded");
        Intrinsics.checkNotNullParameter(r0Var10, "showListToggle");
        Intrinsics.checkNotNullParameter(r0Var11, "loadingState");
        Intrinsics.checkNotNullParameter(bVar3, "infoWindowSelected");
        Intrinsics.checkNotNullParameter(r0Var12, "mapBubbleCTAStyle");
        Intrinsics.checkNotNullParameter(p0Var12, "mapType");
        this.refreshCategoriesTrigger = r0Var;
        this.refreshDataTrigger = p0Var;
        this.headerUpdated = r0Var2;
        this.selectedCategoryIdWithFilter = p0Var2;
        this.currentCategory = p0Var3;
        this.categories = list;
        this.facilityTypeList = list2;
        this.showCategorySelector = r0Var3;
        this.currentFilterState = filterState;
        this.facilityFilter = p0Var4;
        this.filterCountUpdate = p0Var5;
        this.guestOnProperty = r0Var4;
        this.listData = p0Var6;
        this.mapData = p0Var7;
        this.groupedMapItems = p0Var8;
        this.bottomSheetState = r0Var5;
        this.bottomSheetSlide = r0Var6;
        this.scrollToTop = bVar;
        this.selectedListItem = bVar2;
        this.showListLoader = r0Var7;
        this.boundsData = p0Var9;
        this.filterLocationsBounds = p0Var10;
        this.selectedClusterItem = cVar;
        this.nearbyMapItems = list3;
        this.clusterData = r0Var8;
        this.pinStackDialogData = r0Var9;
        this.timeTravelNeeded = p0Var11;
        this.showListToggle = r0Var10;
        this.loadingState = r0Var11;
        this.infoWindowSelected = bVar3;
        this.isTrackedAnalyticsState = z;
        this.cleanMapPinCacheBeforeUpdate = z2;
        this.mapBubbleCTAStyle = r0Var12;
        this.mapType = p0Var12;
        r0<HeaderModel> r0Var13 = new r0<>();
        this._header = r0Var13;
        this.header = r0Var13;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<Void> A() {
        return this.scrollToTop;
    }

    @NotNull
    public final p0<Pair<CategoryItem, ro.q>> B() {
        return this.selectedCategoryIdWithFilter;
    }

    @Nullable
    public final po.c<MapPinModel> C() {
        return this.selectedClusterItem;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<k> D() {
        return this.selectedListItem;
    }

    @NotNull
    public final r0<Boolean> E() {
        return this.showCategorySelector;
    }

    @NotNull
    public final r0<Boolean> F() {
        return this.showListLoader;
    }

    @NotNull
    public final r0<Boolean> G() {
        return this.showListToggle;
    }

    @NotNull
    public final p0<List<MapPinModel>> H() {
        return this.timeTravelNeeded;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final boolean getIsTrackedAnalyticsState() {
        return this.isTrackedAnalyticsState;
    }

    public final void J(@NotNull List<CategoryItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.categories = list;
    }

    public final void K(boolean z) {
        this.cleanMapPinCacheBeforeUpdate = z;
    }

    public final void L(@Nullable FilterState filterState) {
        this.currentFilterState = filterState;
    }

    public final void M(@NotNull List<GenericFacilityTypeUIModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.facilityTypeList = list;
    }

    public final void N(@Nullable HeaderModel headerModel) {
        this._header.setValue(headerModel);
    }

    public final void O(@Nullable List<MapPinModel> list) {
        this.nearbyMapItems = list;
    }

    public final void P(@Nullable po.c<MapPinModel> cVar) {
        this.selectedClusterItem = cVar;
    }

    public final void Q(boolean z) {
        this.isTrackedAnalyticsState = z;
    }

    @NotNull
    public final r0<Float> a() {
        return this.bottomSheetSlide;
    }

    @NotNull
    public final r0<Integer> b() {
        return this.bottomSheetState;
    }

    @NotNull
    public final p0<Pair<List<com.disney.wdpro.commons.utils.p>, Boolean>> c() {
        return this.boundsData;
    }

    @NotNull
    public final List<CategoryItem> d() {
        return this.categories;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getCleanMapPinCacheBeforeUpdate() {
        return this.cleanMapPinCacheBeforeUpdate;
    }

    @NotNull
    public final r0<List<MapPinModel>> f() {
        return this.clusterData;
    }

    @NotNull
    public final p0<CategoryItem> g() {
        return this.currentCategory;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final FilterState getCurrentFilterState() {
        return this.currentFilterState;
    }

    @NotNull
    public final p0<ro.q> i() {
        return this.facilityFilter;
    }

    @NotNull
    public final List<GenericFacilityTypeUIModel> j() {
        return this.facilityTypeList;
    }

    @NotNull
    public final p0<Integer> k() {
        return this.filterCountUpdate;
    }

    @NotNull
    public final p0<List<com.disney.wdpro.commons.utils.q>> l() {
        return this.filterLocationsBounds;
    }

    @NotNull
    public final p0<w0<com.disney.wdpro.commons.utils.p, MapPinModel>> m() {
        return this.groupedMapItems;
    }

    @NotNull
    public final r0<Boolean> n() {
        return this.guestOnProperty;
    }

    @NotNull
    public final m0<HeaderModel> o() {
        return this.header;
    }

    @NotNull
    public final r0<Unit> p() {
        return this.headerUpdated;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<MapPinModel> q() {
        return this.infoWindowSelected;
    }

    @NotNull
    public final p0<MapListData> r() {
        return this.listData;
    }

    @NotNull
    public final r0<LoadingState> s() {
        return this.loadingState;
    }

    @NotNull
    public final r0<mo.a> t() {
        return this.mapBubbleCTAStyle;
    }

    @NotNull
    public final p0<List<MapPinModel>> u() {
        return this.mapData;
    }

    @NotNull
    public final p0<String> v() {
        return this.mapType;
    }

    @Nullable
    public final List<MapPinModel> w() {
        return this.nearbyMapItems;
    }

    @NotNull
    public final r0<List<MapPinModel>> x() {
        return this.pinStackDialogData;
    }

    @NotNull
    public final r0<Unit> y() {
        return this.refreshCategoriesTrigger;
    }

    @NotNull
    public final p0<Unit> z() {
        return this.refreshDataTrigger;
    }

    public /* synthetic */ p(r0 r0Var, p0 p0Var, r0 r0Var2, p0 p0Var2, p0 p0Var3, List list, List list2, r0 r0Var3, FilterState filterState, p0 p0Var4, p0 p0Var5, r0 r0Var4, p0 p0Var6, p0 p0Var7, p0 p0Var8, r0 r0Var5, r0 r0Var6, com.disney.wdpro.commons.livedata.b bVar, com.disney.wdpro.commons.livedata.b bVar2, r0 r0Var7, p0 p0Var9, p0 p0Var10, po.c cVar, List list3, r0 r0Var8, r0 r0Var9, p0 p0Var11, r0 r0Var10, r0 r0Var11, com.disney.wdpro.commons.livedata.b bVar3, boolean z, boolean z2, r0 r0Var12, p0 p0Var12, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        p0 p0Var13;
        r0 r0Var13;
        r0 r0Var14;
        r0 r0Var15;
        r0 r0Var16;
        r0 r0Var17;
        p0 p0Var14;
        com.disney.wdpro.commons.livedata.b bVar4;
        r0 r0Var18;
        r0 r0Var19 = (i & 1) != 0 ? new r0() : r0Var;
        p0 p0Var15 = (i & 2) != 0 ? new p0() : p0Var;
        r0 r0Var20 = (i & 4) != 0 ? new r0() : r0Var2;
        p0 p0Var16 = (i & 8) != 0 ? new p0() : p0Var2;
        p0 p0Var17 = (i & 16) != 0 ? new p0() : p0Var3;
        List listEmptyList = (i & 32) != 0 ? CollectionsKt.emptyList() : list;
        List listEmptyList2 = (i & 64) != 0 ? CollectionsKt.emptyList() : list2;
        r0 r0Var21 = (i & 128) != 0 ? new r0() : r0Var3;
        FilterState filterState2 = (i & 256) != 0 ? null : filterState;
        p0 p0Var18 = (i & 512) != 0 ? new p0() : p0Var4;
        if ((i & 1024) != 0) {
            p0Var13 = new p0();
            p0Var13.setValue(0);
        } else {
            p0Var13 = p0Var5;
        }
        if ((i & 2048) != 0) {
            r0Var13 = new r0();
            r0Var13.setValue(Boolean.FALSE);
        } else {
            r0Var13 = r0Var4;
        }
        p0 p0Var19 = (i & 4096) != 0 ? new p0() : p0Var6;
        p0 p0Var20 = (i & 8192) != 0 ? new p0() : p0Var7;
        p0 p0Var21 = (i & 16384) != 0 ? new p0() : p0Var8;
        if ((i & 32768) != 0) {
            r0Var14 = new r0();
            r0Var14.setValue(5);
        } else {
            r0Var14 = r0Var5;
        }
        r0 r0Var22 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? new r0() : r0Var6;
        com.disney.wdpro.commons.livedata.b bVar5 = (i & 131072) != 0 ? new com.disney.wdpro.commons.livedata.b() : bVar;
        com.disney.wdpro.commons.livedata.b bVar6 = (i & 262144) != 0 ? new com.disney.wdpro.commons.livedata.b() : bVar2;
        r0 r0Var23 = r0Var14;
        if ((i & 524288) != 0) {
            r0Var15 = new r0();
            r0Var15.setValue(Boolean.FALSE);
        } else {
            r0Var15 = r0Var7;
        }
        p0 p0Var22 = (i & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? new p0() : p0Var9;
        p0 p0Var23 = (i & 2097152) != 0 ? new p0() : p0Var10;
        po.c cVar2 = (i & 4194304) != 0 ? null : cVar;
        List list4 = (i & 8388608) != 0 ? null : list3;
        r0 r0Var24 = (i & 16777216) != 0 ? new r0() : r0Var8;
        r0 r0Var25 = (i & 33554432) != 0 ? new r0() : r0Var9;
        p0 p0Var24 = (i & 67108864) != 0 ? new p0() : p0Var11;
        r0 r0Var26 = r0Var15;
        if ((i & 134217728) != 0) {
            r0Var16 = new r0();
            r0Var16.setValue(Boolean.FALSE);
        } else {
            r0Var16 = r0Var10;
        }
        if ((i & 268435456) != 0) {
            r0Var17 = new r0();
            r0Var17.setValue(new LoadingState(false, false, null, 7, null));
        } else {
            r0Var17 = r0Var11;
        }
        com.disney.wdpro.commons.livedata.b bVar7 = (i & 536870912) != 0 ? new com.disney.wdpro.commons.livedata.b() : bVar3;
        boolean z3 = (i & 1073741824) != 0 ? false : z;
        boolean z4 = (i & Integer.MIN_VALUE) != 0 ? false : z2;
        r0 r0Var27 = (i2 & 1) != 0 ? new r0() : r0Var12;
        if ((i2 & 2) != 0) {
            com.disney.wdpro.commons.livedata.b bVar8 = bVar7;
            p0 p0Var25 = new p0();
            p0Var25.setValue("FinderMap");
            bVar4 = bVar8;
            r0Var18 = r0Var17;
            p0Var14 = p0Var25;
        } else {
            p0Var14 = p0Var12;
            bVar4 = bVar7;
            r0Var18 = r0Var17;
        }
        this(r0Var19, p0Var15, r0Var20, p0Var16, p0Var17, listEmptyList, listEmptyList2, r0Var21, filterState2, p0Var18, p0Var13, r0Var13, p0Var19, p0Var20, p0Var21, r0Var23, r0Var22, bVar5, bVar6, r0Var26, p0Var22, p0Var23, cVar2, list4, r0Var24, r0Var25, p0Var24, r0Var16, r0Var18, bVar4, z3, z4, r0Var27, p0Var14);
    }
}
