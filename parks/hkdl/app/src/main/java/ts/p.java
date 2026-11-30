package ts;

import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.r0;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.common.collect.k0;
import java.util.List;
import jt.GenericFacilityTypeUIModel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001Bí\u0004\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\b\u0002\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b0\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\r\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0005\u0012\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\r0\u0005\u0012\u001a\b\u0002\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001b0\u001d0\u0005\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u0002\u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0002\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#\u0012\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020&0#\u0012\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\"\b\u0002\u0010)\u001a\u001c\u0012\u0018\u0012\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\r\u0012\u0004\u0012\u00020\u00110\b0\u0005\u0012\u0014\b\u0002\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\r0\u0005\u0012\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010,\u0012\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010.\u0012\u0016\b\u0002\u00100\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010.0\u0002\u0012\u0014\b\u0002\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0.0\u0002\u0012\u0016\b\u0002\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\r0\u0005\u0012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0002\u0012\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0#\u0012\b\b\u0002\u00107\u001a\u00020\u0011\u0012\b\b\u0002\u00108\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u0002\u0012\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u0005¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00032\b\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\bA\u0010BR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010C\u001a\u0004\bD\u0010ER\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010F\u001a\u0004\bG\u0010HR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010C\u001a\u0004\bI\u0010ER-\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b0\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010F\u001a\u0004\bJ\u0010HR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010F\u001a\u0004\bK\u0010HR(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010L\u001a\u0004\bQ\u0010N\"\u0004\bR\u0010PR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010C\u001a\u0004\bS\u0010ER$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010F\u001a\u0004\bY\u0010HR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010F\u001a\u0004\bZ\u0010HR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010C\u001a\u0004\b[\u0010ER\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010F\u001a\u0004\b\\\u0010HR#\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\r0\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010F\u001a\u0004\b]\u0010HR)\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001b0\u001d0\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010F\u001a\u0004\b^\u0010HR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u00028\u0006¢\u0006\f\n\u0004\b \u0010C\u001a\u0004\b_\u0010ER\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010C\u001a\u0004\b`\u0010ER\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006¢\u0006\f\n\u0004\b%\u0010a\u001a\u0004\bb\u0010cR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020&0#8\u0006¢\u0006\f\n\u0004\b'\u0010a\u001a\u0004\bd\u0010cR\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0006¢\u0006\f\n\u0004\b(\u0010C\u001a\u0004\be\u0010ER1\u0010)\u001a\u001c\u0012\u0018\u0012\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\r\u0012\u0004\u0012\u00020\u00110\b0\u00058\u0006¢\u0006\f\n\u0004\b)\u0010F\u001a\u0004\bf\u0010HR#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\r0\u00058\u0006¢\u0006\f\n\u0004\b+\u0010F\u001a\u0004\bg\u0010HR*\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR*\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010L\u001a\u0004\bm\u0010N\"\u0004\bn\u0010PR%\u00100\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010.0\u00028\u0006¢\u0006\f\n\u0004\b0\u0010C\u001a\u0004\bo\u0010ER#\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0.0\u00028\u0006¢\u0006\f\n\u0004\b1\u0010C\u001a\u0004\bp\u0010ER%\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\r0\u00058\u0006¢\u0006\f\n\u0004\b2\u0010F\u001a\u0004\bq\u0010HR\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0006¢\u0006\f\n\u0004\b3\u0010C\u001a\u0004\br\u0010ER\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00028\u0006¢\u0006\f\n\u0004\b5\u0010C\u001a\u0004\bs\u0010ER\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0#8\u0006¢\u0006\f\n\u0004\b6\u0010a\u001a\u0004\bt\u0010cR\"\u00107\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\"\u00108\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010u\u001a\u0004\bz\u0010w\"\u0004\b{\u0010yR\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u00028\u0006¢\u0006\f\n\u0004\b:\u0010C\u001a\u0004\b|\u0010ER\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u00058\u0006¢\u0006\f\n\u0004\b<\u0010F\u001a\u0004\b}\u0010HR\u001c\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010CR$\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0084\u0001"}, d2 = {"Lts/p;", "", "Landroidx/lifecycle/r0;", "", "refreshCategoriesTrigger", "Landroidx/lifecycle/p0;", "refreshDataTrigger", "headerUpdated", "Lkotlin/Pair;", "Lts/b;", "Lau/q;", "selectedCategoryIdWithFilter", "currentCategory", "", "categories", "Ljt/x;", "facilityTypeList", "", "showCategorySelector", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "currentFilterState", "facilityFilter", "", "filterCountUpdate", "guestOnProperty", "Lts/j;", "listData", "Lts/o;", "mapData", "Lcom/google/common/collect/k0;", "Lbp/p;", "groupedMapItems", "bottomSheetState", "", "bottomSheetSlide", "Lto/b;", "Ljava/lang/Void;", "scrollToTop", "Lts/k;", "selectedListItem", "showListLoader", "boundsData", "Lbp/q;", "filterLocationsBounds", "Lut/c;", "selectedClusterItem", "", "nearbyMapItems", "clusterData", "pinStackDialogData", "timeTravelNeeded", "showListToggle", "Lts/g;", "loadingState", "infoWindowSelected", "isTrackedAnalyticsState", "cleanMapPinCacheBeforeUpdate", "Lrt/a;", "mapBubbleCTAStyle", "", "mapType", "<init>", "(Landroidx/lifecycle/r0;Landroidx/lifecycle/p0;Landroidx/lifecycle/r0;Landroidx/lifecycle/p0;Landroidx/lifecycle/p0;Ljava/util/List;Ljava/util/List;Landroidx/lifecycle/r0;Lcom/disney/wdpro/facilityui/model/finderfilter/f;Landroidx/lifecycle/p0;Landroidx/lifecycle/p0;Landroidx/lifecycle/r0;Landroidx/lifecycle/p0;Landroidx/lifecycle/p0;Landroidx/lifecycle/p0;Landroidx/lifecycle/r0;Landroidx/lifecycle/r0;Lto/b;Lto/b;Landroidx/lifecycle/r0;Landroidx/lifecycle/p0;Landroidx/lifecycle/p0;Lut/c;Ljava/util/List;Landroidx/lifecycle/r0;Landroidx/lifecycle/r0;Landroidx/lifecycle/p0;Landroidx/lifecycle/r0;Landroidx/lifecycle/r0;Lto/b;ZZLandroidx/lifecycle/r0;Landroidx/lifecycle/p0;)V", "Lts/f;", "headerModel", "N", "(Lts/f;)V", "Landroidx/lifecycle/r0;", "y", "()Landroidx/lifecycle/r0;", "Landroidx/lifecycle/p0;", "z", "()Landroidx/lifecycle/p0;", "p", "B", "g", "Ljava/util/List;", "d", "()Ljava/util/List;", "J", "(Ljava/util/List;)V", "j", "M", "E", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "h", "()Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "L", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;)V", "i", "k", "n", "r", "u", "m", "b", "a", "Lto/b;", "A", "()Lto/b;", "D", "F", "c", "l", "Lut/c;", "C", "()Lut/c;", "P", "(Lut/c;)V", "w", "O", "f", "x", "H", "G", "s", "q", "Z", "I", "()Z", "Q", "(Z)V", "e", "K", "t", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "_header", "Landroidx/lifecycle/m0;", "header", "Landroidx/lifecycle/m0;", "o", "()Landroidx/lifecycle/m0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapViewData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapViewData.kt\ncom/disney/wdpro/facilityui/datasources/dtos/MapViewData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class p {
    private final r0<HeaderModel> _header;
    private final r0<Float> bottomSheetSlide;
    private final r0<Integer> bottomSheetState;
    private final p0<Pair<List<bp.p>, Boolean>> boundsData;
    private List<CategoryItem> categories;
    private boolean cleanMapPinCacheBeforeUpdate;
    private final r0<List<MapPinModel>> clusterData;
    private final p0<CategoryItem> currentCategory;
    private FilterState currentFilterState;
    private final p0<au.q> facilityFilter;
    private List<GenericFacilityTypeUIModel> facilityTypeList;
    private final p0<Integer> filterCountUpdate;
    private final p0<List<bp.q>> filterLocationsBounds;
    private final p0<k0<bp.p, MapPinModel>> groupedMapItems;
    private final r0<Boolean> guestOnProperty;
    private final m0<HeaderModel> header;
    private final r0<Unit> headerUpdated;
    private final to.b<MapPinModel> infoWindowSelected;
    private boolean isTrackedAnalyticsState;
    private final p0<MapListData> listData;
    private final r0<LoadingState> loadingState;
    private final r0<rt.a> mapBubbleCTAStyle;
    private final p0<List<MapPinModel>> mapData;
    private final p0<String> mapType;
    private List<MapPinModel> nearbyMapItems;
    private final r0<List<MapPinModel>> pinStackDialogData;
    private final r0<Unit> refreshCategoriesTrigger;
    private final p0<Unit> refreshDataTrigger;
    private final to.b<Void> scrollToTop;
    private final p0<Pair<CategoryItem, au.q>> selectedCategoryIdWithFilter;
    private ut.c<MapPinModel> selectedClusterItem;
    private final to.b<k> selectedListItem;
    private final r0<Boolean> showCategorySelector;
    private final r0<Boolean> showListLoader;
    private final r0<Boolean> showListToggle;
    private final p0<List<MapPinModel>> timeTravelNeeded;

    public p(r0<Unit> r0Var, p0<Unit> p0Var, r0<Unit> r0Var2, p0<Pair<CategoryItem, au.q>> p0Var2, p0<CategoryItem> p0Var3, List<CategoryItem> list, List<GenericFacilityTypeUIModel> list2, r0<Boolean> r0Var3, FilterState filterState, p0<au.q> p0Var4, p0<Integer> p0Var5, r0<Boolean> r0Var4, p0<MapListData> p0Var6, p0<List<MapPinModel>> p0Var7, p0<k0<bp.p, MapPinModel>> p0Var8, r0<Integer> r0Var5, r0<Float> r0Var6, to.b<Void> bVar, to.b<k> bVar2, r0<Boolean> r0Var7, p0<Pair<List<bp.p>, Boolean>> p0Var9, p0<List<bp.q>> p0Var10, ut.c<MapPinModel> cVar, List<MapPinModel> list3, r0<List<MapPinModel>> r0Var8, r0<List<MapPinModel>> r0Var9, p0<List<MapPinModel>> p0Var11, r0<Boolean> r0Var10, r0<LoadingState> r0Var11, to.b<MapPinModel> bVar3, boolean z, boolean z2, r0<rt.a> r0Var12, p0<String> p0Var12) {
        Intrinsics.checkNotNullParameter(r0Var, "refreshCategoriesTrigger");
        Intrinsics.checkNotNullParameter(p0Var, "refreshDataTrigger");
        Intrinsics.checkNotNullParameter(r0Var2, "headerUpdated");
        Intrinsics.checkNotNullParameter(p0Var2, "selectedCategoryIdWithFilter");
        Intrinsics.checkNotNullParameter(p0Var3, "currentCategory");
        Intrinsics.checkNotNullParameter(list, "categories");
        Intrinsics.checkNotNullParameter(list2, "facilityTypeList");
        Intrinsics.checkNotNullParameter(r0Var3, "showCategorySelector");
        Intrinsics.checkNotNullParameter(p0Var4, "facilityFilter");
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

    public final to.b<Void> A() {
        return this.scrollToTop;
    }

    public final p0<Pair<CategoryItem, au.q>> B() {
        return this.selectedCategoryIdWithFilter;
    }

    public final ut.c<MapPinModel> C() {
        return this.selectedClusterItem;
    }

    public final to.b<k> D() {
        return this.selectedListItem;
    }

    public final r0<Boolean> E() {
        return this.showCategorySelector;
    }

    public final r0<Boolean> F() {
        return this.showListLoader;
    }

    public final r0<Boolean> G() {
        return this.showListToggle;
    }

    public final p0<List<MapPinModel>> H() {
        return this.timeTravelNeeded;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final boolean getIsTrackedAnalyticsState() {
        return this.isTrackedAnalyticsState;
    }

    public final void J(List<CategoryItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.categories = list;
    }

    public final void K(boolean z) {
        this.cleanMapPinCacheBeforeUpdate = z;
    }

    public final void L(FilterState filterState) {
        this.currentFilterState = filterState;
    }

    public final void M(List<GenericFacilityTypeUIModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.facilityTypeList = list;
    }

    public final void N(HeaderModel headerModel) {
        this._header.setValue(headerModel);
    }

    public final void O(List<MapPinModel> list) {
        this.nearbyMapItems = list;
    }

    public final void P(ut.c<MapPinModel> cVar) {
        this.selectedClusterItem = cVar;
    }

    public final void Q(boolean z) {
        this.isTrackedAnalyticsState = z;
    }

    public final r0<Float> a() {
        return this.bottomSheetSlide;
    }

    public final r0<Integer> b() {
        return this.bottomSheetState;
    }

    public final p0<Pair<List<bp.p>, Boolean>> c() {
        return this.boundsData;
    }

    public final List<CategoryItem> d() {
        return this.categories;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getCleanMapPinCacheBeforeUpdate() {
        return this.cleanMapPinCacheBeforeUpdate;
    }

    public final r0<List<MapPinModel>> f() {
        return this.clusterData;
    }

    public final p0<CategoryItem> g() {
        return this.currentCategory;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final FilterState getCurrentFilterState() {
        return this.currentFilterState;
    }

    public final p0<au.q> i() {
        return this.facilityFilter;
    }

    public final List<GenericFacilityTypeUIModel> j() {
        return this.facilityTypeList;
    }

    public final p0<Integer> k() {
        return this.filterCountUpdate;
    }

    public final p0<List<bp.q>> l() {
        return this.filterLocationsBounds;
    }

    public final p0<k0<bp.p, MapPinModel>> m() {
        return this.groupedMapItems;
    }

    public final r0<Boolean> n() {
        return this.guestOnProperty;
    }

    public final m0<HeaderModel> o() {
        return this.header;
    }

    public final r0<Unit> p() {
        return this.headerUpdated;
    }

    public final to.b<MapPinModel> q() {
        return this.infoWindowSelected;
    }

    public final p0<MapListData> r() {
        return this.listData;
    }

    public final r0<LoadingState> s() {
        return this.loadingState;
    }

    public final r0<rt.a> t() {
        return this.mapBubbleCTAStyle;
    }

    public final p0<List<MapPinModel>> u() {
        return this.mapData;
    }

    public final p0<String> v() {
        return this.mapType;
    }

    public final List<MapPinModel> w() {
        return this.nearbyMapItems;
    }

    public final r0<List<MapPinModel>> x() {
        return this.pinStackDialogData;
    }

    public final r0<Unit> y() {
        return this.refreshCategoriesTrigger;
    }

    public final p0<Unit> z() {
        return this.refreshDataTrigger;
    }

    public /* synthetic */ p(r0 r0Var, p0 p0Var, r0 r0Var2, p0 p0Var2, p0 p0Var3, List list, List list2, r0 r0Var3, FilterState filterState, p0 p0Var4, p0 p0Var5, r0 r0Var4, p0 p0Var6, p0 p0Var7, p0 p0Var8, r0 r0Var5, r0 r0Var6, to.b bVar, to.b bVar2, r0 r0Var7, p0 p0Var9, p0 p0Var10, ut.c cVar, List list3, r0 r0Var8, r0 r0Var9, p0 p0Var11, r0 r0Var10, r0 r0Var11, to.b bVar3, boolean z, boolean z2, r0 r0Var12, p0 p0Var12, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        p0 p0Var13;
        r0 r0Var13;
        r0 r0Var14;
        r0 r0Var15;
        r0 r0Var16;
        r0 r0Var17;
        p0 p0Var14;
        to.b bVar4;
        r0 r0Var18;
        r0 r0Var19 = (i & 1) != 0 ? new r0() : r0Var;
        p0 p0Var15 = (i & 2) != 0 ? new p0() : p0Var;
        r0 r0Var20 = (i & 4) != 0 ? new r0() : r0Var2;
        p0 p0Var16 = (i & 8) != 0 ? new p0() : p0Var2;
        p0 p0Var17 = (i & 16) != 0 ? new p0() : p0Var3;
        List listEmptyList = (i & 32) != 0 ? CollectionsKt.emptyList() : list;
        List listEmptyList2 = (i & 64) != 0 ? CollectionsKt.emptyList() : list2;
        r0 r0Var21 = (i & Barcode.ITF) != 0 ? new r0() : r0Var3;
        FilterState filterState2 = (i & 256) != 0 ? null : filterState;
        p0 p0Var18 = (i & Barcode.UPC_A) != 0 ? new p0() : p0Var4;
        if ((i & Barcode.UPC_E) != 0) {
            p0Var13 = new p0();
            p0Var13.setValue(0);
        } else {
            p0Var13 = p0Var5;
        }
        if ((i & Barcode.PDF417) != 0) {
            r0Var13 = new r0();
            r0Var13.setValue(Boolean.FALSE);
        } else {
            r0Var13 = r0Var4;
        }
        p0 p0Var19 = (i & Barcode.AZTEC) != 0 ? new p0() : p0Var6;
        p0 p0Var20 = (i & 8192) != 0 ? new p0() : p0Var7;
        p0 p0Var21 = (i & 16384) != 0 ? new p0() : p0Var8;
        if ((i & 32768) != 0) {
            r0Var14 = new r0();
            r0Var14.setValue(5);
        } else {
            r0Var14 = r0Var5;
        }
        r0 r0Var22 = (i & 65536) != 0 ? new r0() : r0Var6;
        to.b bVar5 = (i & 131072) != 0 ? new to.b() : bVar;
        to.b bVar6 = (i & 262144) != 0 ? new to.b() : bVar2;
        r0 r0Var23 = r0Var14;
        if ((i & 524288) != 0) {
            r0Var15 = new r0();
            r0Var15.setValue(Boolean.FALSE);
        } else {
            r0Var15 = r0Var7;
        }
        p0 p0Var22 = (i & 1048576) != 0 ? new p0() : p0Var9;
        p0 p0Var23 = (i & 2097152) != 0 ? new p0() : p0Var10;
        ut.c cVar2 = (i & 4194304) != 0 ? null : cVar;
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
        to.b bVar7 = (i & 536870912) != 0 ? new to.b() : bVar3;
        boolean z3 = (i & 1073741824) != 0 ? false : z;
        boolean z4 = (i & Integer.MIN_VALUE) != 0 ? false : z2;
        r0 r0Var27 = (i2 & 1) != 0 ? new r0() : r0Var12;
        if ((i2 & 2) != 0) {
            to.b bVar8 = bVar7;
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
