package com.disney.wdpro.tangram.core.adapter;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facility.business.AssembleFacilityDecoder;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.core.protocol.ControlBinder;
import com.disney.wdpro.tangram.core.protocol.ControlBinderResolver;
import com.disney.wdpro.tangram.core.protocol.LayoutBinder;
import com.disney.wdpro.tangram.core.protocol.LayoutBinderResolver;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.vlayout.LayoutHelper;
import com.disney.wdpro.tangram.vlayout.Range;
import com.disney.wdpro.tangram.vlayout.VirtualLayoutAdapter;
import com.disney.wdpro.tangram.vlayout.VirtualLayoutManager;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0014\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003BQ\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u001c\u0010\n\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\b\u0001\u0012\u00020\u00050\f0\u000b\u0012\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J$\u0010&\u001a\u00020$2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0014J\u0014\u0010)\u001a\u00020$2\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000!J\u001c\u0010)\u001a\u00020$2\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010+\u001a\u00020,J\u0016\u0010-\u001a\u00020$2\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016JN\u0010.\u001a\b\u0012\u0004\u0012\u00020/0!2\u0010\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010!2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00010\u00192\u001e\u00101\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00028\u00000\u00140\u0019H\u0014J\u001d\u00102\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010!2\u0006\u00103\u001a\u00028\u0000H$¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u00162\u0006\u00106\u001a\u00028\u0001¢\u0006\u0002\u00107J&\u00108\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u0016H\u0016JF\u0010<\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u0002H=0\u0004\"\n\b\u0002\u0010=*\u0004\u0018\u00010\u00052\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u0002H=0\f2\u0006\u0010?\u001a\u00020\u00072\b\u00109\u001a\u0004\u0018\u00010:H&J&\u0010@\u001a\u00020$2\u0014\u0010A\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010B\u001a\u00020\u0016H\u0016J\u001e\u0010C\u001a\u00020$2\u0014\u0010A\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0016J\u001e\u0010D\u001a\u00020$2\u0014\u0010A\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0016J\u001e\u0010E\u001a\u00020$2\u0014\u0010A\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0016J\b\u0010F\u001a\u00020$H\u0016J\"\u0010G\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010H\u001a\u00020\u0016J\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u00103\u001a\u00020JJ\u0013\u0010K\u001a\u00020\u00162\u0006\u00103\u001a\u00028\u0000¢\u0006\u0002\u00107J\u000e\u0010L\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u0016J\u000e\u0010M\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u0016J\u0018\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u0006\u0010N\u001a\u00020OH&J\u0012\u0010P\u001a\u0004\u0018\u00010J2\u0006\u0010N\u001a\u00020OH&J\u0012\u0010Q\u001a\u00020\u00162\b\u0010R\u001a\u0004\u0018\u00010OH&J\u0012\u0010S\u001a\u00020\u00162\b\u0010R\u001a\u0004\u0018\u00010OH&J\u0015\u0010T\u001a\u00020O2\u0006\u00103\u001a\u00028\u0000H&¢\u0006\u0002\u0010UJ\u0010\u0010V\u001a\u00020O2\u0006\u0010;\u001a\u00020\u0016H&J\u0015\u0010W\u001a\u00020\u00162\u0006\u0010X\u001a\u00028\u0001H&¢\u0006\u0002\u00107J\u0010\u0010Y\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u0016H\u0016J\u0010\u0010Z\u001a\u00020[2\u0006\u0010B\u001a\u00020\u0016H\u0016J\b\u0010\\\u001a\u00020\u0016H\u0016J\u0012\u0010]\u001a\u00020$2\b\b\u0002\u0010^\u001a\u00020,H\u0007J\u001c\u0010_\u001a\u00020$2\u0006\u0010`\u001a\u00020\u00162\f\u0010a\u001a\b\u0012\u0004\u0012\u00028\u00000!J\u0010\u0010b\u001a\u00020$2\u0006\u0010B\u001a\u00020\u0016H&J\u0015\u0010b\u001a\u00020$2\u0006\u0010c\u001a\u00028\u0001H&¢\u0006\u0002\u0010dJ\u0015\u0010e\u001a\u00020$2\u0006\u0010f\u001a\u00028\u0000H&¢\u0006\u0002\u0010dJ \u0010g\u001a\u00020$2\u0006\u0010B\u001a\u00020\u00162\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010!H&J \u0010h\u001a\u00020$2\u0006\u0010H\u001a\u00020\u00162\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010!H&J(\u0010i\u001a\u00020$2\u000e\u0010j\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010!2\u000e\u0010k\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010!H&J\u001d\u0010i\u001a\u00020$2\u0006\u0010l\u001a\u00028\u00002\u0006\u0010m\u001a\u00028\u0000H&¢\u0006\u0002\u0010nR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\b\u0001\u0012\u00020\u00050\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000RF\u0010\u0012\u001a6\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00028\u00000\u00140\u0013j\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00028\u00000\u0014`\u00178\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00198\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00198F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010!8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001f¨\u0006o"}, d2 = {"Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;", "C", NBSSpanMetricUnit.Byte, "Lcom/disney/wdpro/tangram/vlayout/VirtualLayoutAdapter;", "Lcom/disney/wdpro/tangram/core/adapter/BinderViewHolder;", "Landroid/view/View;", "mContext", "Landroid/content/Context;", "layoutManager", "Lcom/disney/wdpro/tangram/vlayout/VirtualLayoutManager;", "mCompBinderResolver", "Lcom/disney/wdpro/tangram/core/protocol/ControlBinderResolver;", "Lcom/disney/wdpro/tangram/core/protocol/ControlBinder;", "mCardBinderResolver", "Lcom/disney/wdpro/tangram/core/protocol/LayoutBinderResolver;", "Lcom/disney/wdpro/tangram/core/protocol/LayoutBinder;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/tangram/vlayout/VirtualLayoutManager;Lcom/disney/wdpro/tangram/core/protocol/ControlBinderResolver;Lcom/disney/wdpro/tangram/core/protocol/LayoutBinderResolver;)V", "mCardRanges", "Ljava/util/ArrayList;", "Landroid/util/Pair;", "Lcom/disney/wdpro/tangram/vlayout/Range;", "", "Lkotlin/collections/ArrayList;", "mData", "", "oldGroupsMap", "Landroid/util/SparseArray;", "newGroupMap", "groups", "getGroups", "()Ljava/util/List;", "components", "", "getComponents", "createSnapshot", "", "diffWithSnapshot", "diffGroup", AssembleFacilityDecoder.FACILITIES_KEY_ADDED, AssembleFacilityDecoder.FACILITIES_KEY_REMOVED, "setData", "cards", "silence", "", "appendGroup", "transformCards", "Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "data", "rangeCardList", "getItems", "card", "(Ljava/lang/Object;)Ljava/util/List;", "getPositionByItem", "c", "(Ljava/lang/Object;)I", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "createViewHolder", "V", "binder", "context", "onBindViewHolder", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onViewAttachedToWindow", "onViewDetachedFromWindow", "onViewRecycled", "destroy", "getCardRange", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "getCardRangeForCard", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "findCardIndexForCard", "findCardIndexFor", "findCardIfIsFirstCell", "id", "", "getCardById", "findLastPositionOfCell", "type", "findFirstPositionOfCell", "getCardStringType", "(Ljava/lang/Object;)Ljava/lang/String;", "getCellTypeFromItemType", "getItemType", MapController.ITEM_LAYER_TAG, "getItemViewType", "getItemId", "", "getItemCount", "notifyUpdate", "layoutUpdated", "replaceGroup", "replaced", "newGroupList", "removeComponent", "component", "(Ljava/lang/Object;)V", "removeComponents", "group", "insertComponents", "insertBatchComponents", "replaceComponent", "oldComponent", "newComponent", "oldGroup", "newGroup", "(Ljava/lang/Object;Ljava/lang/Object;)V", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class GroupBasicAdapter<C, B> extends VirtualLayoutAdapter<BinderViewHolder<B, ? extends View>> {
    private final LayoutBinderResolver<C, ? extends LayoutBinder<C>> mCardBinderResolver;
    protected ArrayList<Pair<Range<Integer>, C>> mCardRanges;
    private final ControlBinderResolver<? extends ControlBinder<B, ? extends View>> mCompBinderResolver;
    private final Context mContext;
    protected List<B> mData;
    private final SparseArray<C> newGroupMap;
    private final SparseArray<C> oldGroupsMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupBasicAdapter(Context mContext, VirtualLayoutManager layoutManager, ControlBinderResolver<? extends ControlBinder<B, ? extends View>> mCompBinderResolver, LayoutBinderResolver<C, ? extends LayoutBinder<C>> mCardBinderResolver) {
        super(layoutManager);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(mCompBinderResolver, "mCompBinderResolver");
        Intrinsics.checkNotNullParameter(mCardBinderResolver, "mCardBinderResolver");
        this.mContext = mContext;
        this.mCompBinderResolver = mCompBinderResolver;
        this.mCardBinderResolver = mCardBinderResolver;
        this.mCardRanges = new ArrayList<>();
        this.mData = new LinkedList();
        this.oldGroupsMap = new SparseArray<>(64);
        this.newGroupMap = new SparseArray<>(64);
    }

    private final void createSnapshot() {
        this.oldGroupsMap.clear();
        for (C c : getGroups()) {
            this.oldGroupsMap.put(System.identityHashCode(c), c);
        }
    }

    private final void diffWithSnapshot() {
        this.newGroupMap.clear();
        for (C c : getGroups()) {
            this.newGroupMap.put(System.identityHashCode(c), c);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = this.newGroupMap.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = this.newGroupMap.keyAt(i);
            if (this.oldGroupsMap.get(iKeyAt) != null) {
                this.oldGroupsMap.remove(iKeyAt);
                linkedHashSet.add(Integer.valueOf(iKeyAt));
            }
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            this.newGroupMap.remove(((Number) it.next()).intValue());
        }
        diffGroup(this.newGroupMap, this.oldGroupsMap);
        this.oldGroupsMap.clear();
        this.newGroupMap.clear();
    }

    public static /* synthetic */ void notifyUpdate$default(GroupBasicAdapter groupBasicAdapter, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyUpdate");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        groupBasicAdapter.notifyUpdate(z);
    }

    public void appendGroup(List<? extends C> cards) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        if (cards.isEmpty()) {
            return;
        }
        createSnapshot();
        ArrayList<Pair<Range<Integer>, C>> arrayList = this.mCardRanges;
        arrayList.ensureCapacity(arrayList.size() + cards.size());
        LinkedList linkedList = new LinkedList(getLayoutHelpers());
        linkedList.addAll(transformCards(cards, this.mData, this.mCardRanges));
        setLayoutHelpers(linkedList);
        diffWithSnapshot();
        notifyDataSetChanged();
    }

    public abstract <V extends View> BinderViewHolder<B, V> createViewHolder(ControlBinder<B, V> binder, Context context, ViewGroup parent);

    public void destroy() {
    }

    protected void diffGroup(SparseArray<C> added, SparseArray<C> removed) {
        Intrinsics.checkNotNullParameter(added, "added");
        Intrinsics.checkNotNullParameter(removed, "removed");
    }

    public final int findCardIfIsFirstCell(int position) {
        int iFindCardIndexFor = findCardIndexFor(position);
        Integer num = (Integer) ((Range) this.mCardRanges.get(iFindCardIndexFor).first).getLower();
        if (num != null && position == num.intValue()) {
            return iFindCardIndexFor;
        }
        return -1;
    }

    public final int findCardIndexFor(int position) {
        int size = this.mCardRanges.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            Pair<Range<Integer>, C> pair = this.mCardRanges.get(i2);
            Intrinsics.checkNotNullExpressionValue(pair, "get(...)");
            Pair<Range<Integer>, C> pair2 = pair;
            if (((Number) ((Range) pair2.first).getLower()).intValue() <= position && ((Number) ((Range) pair2.first).getUpper()).intValue() > position) {
                return i2;
            }
            if (((Number) ((Range) pair2.first).getUpper()).intValue() <= position) {
                i = i2 + 1;
            } else {
                size = i2 - 1;
            }
        }
        return -1;
    }

    public final int findCardIndexForCard(C card) {
        int i = 0;
        for (Object obj : this.mCardRanges) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((Pair) obj).second == card) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    public abstract int findFirstPositionOfCell(String type);

    public abstract int findLastPositionOfCell(String type);

    public abstract Card getCardById(String id);

    public final Pair<Range<Integer>, C> getCardRange(int index) {
        return (Pair) CollectionsKt.getOrNull(this.mCardRanges, index);
    }

    public abstract Range<Integer> getCardRange(String id);

    /* JADX WARN: Multi-variable type inference failed */
    public final Range<Integer> getCardRangeForCard(Card card) {
        Intrinsics.checkNotNullParameter(card, "card");
        Pair pair = (Pair) CollectionsKt.getOrNull(this.mCardRanges, findCardIndexForCard(card));
        if (pair != null) {
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            return (Range) first;
        }
        Range<Integer> rangeCreate = Range.create(-1, -1);
        Intrinsics.checkNotNullExpressionValue(rangeCreate, "create(...)");
        return rangeCreate;
    }

    public abstract String getCardStringType(C card);

    public abstract String getCellTypeFromItemType(int viewType);

    public final List<B> getComponents() {
        return new ArrayList(this.mData);
    }

    public final List<C> getGroups() {
        ArrayList<Pair<Range<Integer>, C>> arrayList = this.mCardRanges;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Pair) it.next()).second);
        }
        return CollectionsKt.toMutableList((Collection) arrayList2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public abstract int getItemType(B item);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return getItemType(this.mData.get(position));
    }

    protected abstract List<B> getItems(C card);

    public final int getPositionByItem(B c) {
        return this.mData.indexOf(c);
    }

    public abstract void insertBatchComponents(int index, List<? extends C> group);

    public abstract void insertComponents(int position, List<? extends B> components);

    public final void notifyUpdate() {
        notifyUpdate$default(this, false, 1, null);
    }

    public final void notifyUpdate(boolean layoutUpdated) {
        if (layoutUpdated) {
            setData(getGroups());
        } else {
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((BinderViewHolder) viewHolder, i);
    }

    public void onBindViewHolder(BinderViewHolder<B, ? extends View> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        B b = this.mData.get(position);
        int iFindCardIfIsFirstCell = findCardIfIsFirstCell(position);
        if (iFindCardIfIsFirstCell <= -1 || !(getGroups().get(iFindCardIfIsFirstCell) instanceof Card)) {
            holder.bind(b);
            return;
        }
        C c = getGroups().get(iFindCardIfIsFirstCell);
        Intrinsics.checkNotNull(c, "null cannot be cast to non-null type com.disney.wdpro.tangram.dataparser.concrete.Card");
        holder.bind(b, (Card) c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BinderViewHolder<B, ? extends View> onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        String cellTypeFromItemType = getCellTypeFromItemType(viewType);
        ControlBinder<B, ? extends View> controlBinderCreate = this.mCompBinderResolver.create(cellTypeFromItemType);
        if (controlBinderCreate == 0) {
            HashMap map = new HashMap();
            map.put("type", cellTypeFromItemType);
            map.put("binderResolver", this.mCompBinderResolver.toString());
        }
        Intrinsics.checkNotNull(controlBinderCreate);
        BinderViewHolder<B, ? extends View> binderViewHolder = (BinderViewHolder<B, ? extends View>) createViewHolder(controlBinderCreate, this.mContext, parent);
        Intrinsics.checkNotNull(binderViewHolder, "null cannot be cast to non-null type com.disney.wdpro.tangram.core.adapter.BinderViewHolder<B of com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter, out android.view.View>");
        return binderViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(BinderViewHolder<B, ? extends View> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow((RecyclerView.ViewHolder) holder);
        holder.viewAttachedFromWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(BinderViewHolder<B, ? extends View> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow((RecyclerView.ViewHolder) holder);
        holder.viewDetachedFromWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(BinderViewHolder<B, ? extends View> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.unbind();
    }

    public abstract void removeComponent(int position);

    public abstract void removeComponent(B component);

    public abstract void removeComponents(C group);

    public abstract void replaceComponent(C oldGroup, C newGroup);

    public abstract void replaceComponent(List<? extends B> oldComponent, List<? extends B> newComponent);

    public final void replaceGroup(int replaced, List<? extends C> newGroupList) {
        Intrinsics.checkNotNullParameter(newGroupList, "newGroupList");
        if (replaced < 0 || replaced >= this.mCardRanges.size()) {
            return;
        }
        List<? extends C> list = newGroupList;
        if (list.isEmpty()) {
            return;
        }
        List<? extends C> mutableList = CollectionsKt.toMutableList((Collection) list);
        if (mutableList.addAll(replaced + 1, list)) {
            mutableList.remove(replaced);
            setData(mutableList);
        }
    }

    public final void setData(List<? extends C> cards) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        setData(cards, false);
    }

    public final void setData(List<? extends C> cards, boolean silence) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        createSnapshot();
        this.mCardRanges.clear();
        this.mData.clear();
        if (cards.isEmpty()) {
            setLayoutHelpers(CollectionsKt.emptyList());
        } else {
            this.mCardRanges.ensureCapacity(cards.size());
            setLayoutHelpers(transformCards(cards, this.mData, this.mCardRanges));
        }
        diffWithSnapshot();
        if (silence) {
            return;
        }
        notifyDataSetChanged();
    }

    protected List<LayoutHelper> transformCards(List<? extends C> cards, List<B> data, List<Pair<Range<Integer>, C>> rangeCardList) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(rangeCardList, "rangeCardList");
        List<? extends C> list = cards;
        if (list == null || list.isEmpty()) {
            return new LinkedList();
        }
        int size = data.size();
        ArrayList arrayList = new ArrayList(cards.size());
        int size2 = cards.size();
        for (int i = 0; i < size2; i++) {
            C c = cards.get(i);
            if (c != null) {
                String cardStringType = getCardStringType(c);
                List<B> items = getItems(c);
                if (items != null) {
                    data.addAll(items);
                    int size3 = items.size() + size;
                    Pair<Range<Integer>, C> pairCreate = Pair.create(Range.create(Integer.valueOf(size), Integer.valueOf(size3)), c);
                    Intrinsics.checkNotNullExpressionValue(pairCreate, "create(...)");
                    rangeCardList.add(pairCreate);
                    LayoutBinder<C> layoutBinderCreate = this.mCardBinderResolver.create(cardStringType);
                    LayoutHelper helper = layoutBinderCreate != null ? layoutBinderCreate.getHelper(cardStringType, c) : null;
                    if (helper != null) {
                        helper.setItemCount(items.size());
                        arrayList.add(helper);
                    }
                    size = size3;
                }
            }
        }
        return arrayList;
    }
}
