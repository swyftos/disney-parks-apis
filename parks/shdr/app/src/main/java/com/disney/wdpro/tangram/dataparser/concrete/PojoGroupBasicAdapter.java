package com.disney.wdpro.tangram.dataparser.concrete;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.tangram.MVHelper;
import com.disney.wdpro.tangram.core.adapter.BinderViewHolder;
import com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter;
import com.disney.wdpro.tangram.core.protocol.ControlBinder;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.vlayout.Range;
import com.disney.wdpro.tangram.vlayout.VirtualLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class PojoGroupBasicAdapter extends GroupBasicAdapter<Card, BaseCell> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final AtomicInteger atomicTypeId;
    private int mLastBindPosition;
    private MVHelper mvHelper;
    private final SparseArray<String> typeIdList;
    private final Map<String, Integer> typeToIdMap;

    PojoGroupBasicAdapter(Context context, VirtualLayoutManager virtualLayoutManager, BaseCellBinderResolver baseCellBinderResolver, BaseCardBinderResolver baseCardBinderResolver, MVHelper mVHelper) {
        super(context, virtualLayoutManager, baseCellBinderResolver, baseCardBinderResolver);
        this.mLastBindPosition = -1;
        this.typeIdList = new SparseArray<>(64);
        this.typeToIdMap = new ConcurrentHashMap(64);
        this.atomicTypeId = new AtomicInteger(0);
        this.mvHelper = mVHelper;
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public void appendGroup(List<? extends Card> list) {
        super.appendGroup(list);
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public <V extends View> BinderViewHolder<BaseCell, V> createViewHolder(ControlBinder<BaseCell, V> controlBinder, Context context, ViewGroup viewGroup) {
        return new BinderViewHolder<>(controlBinder.createView(context, viewGroup), controlBinder);
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public void destroy() {
        super.destroy();
        int size = this.mCardRanges.size();
        for (int i = 0; i < size; i++) {
            ((Card) ((Pair) this.mCardRanges.get(i)).second).removed();
        }
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    protected void diffGroup(SparseArray<Card> sparseArray, SparseArray<Card> sparseArray2) {
        int size = sparseArray2.size();
        for (int i = 0; i < size; i++) {
            Card card = sparseArray2.get(sparseArray2.keyAt(i));
            if (card != null) {
                try {
                    card.removed();
                } catch (Exception unused) {
                }
            }
        }
        int size2 = sparseArray.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Card card2 = sparseArray.get(sparseArray.keyAt(i2));
            if (card2 != null) {
                try {
                    card2.added();
                } catch (Exception unused2) {
                }
            }
        }
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public int findFirstPositionOfCell(String str) {
        List<BaseCell> components = getComponents();
        int size = components.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(components.get(i).getStringType())) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public int findLastPositionOfCell(String str) {
        List<BaseCell> components = getComponents();
        for (int size = components.size() - 1; size >= 0; size--) {
            if (str.equals(components.get(size).getStringType())) {
                return size;
            }
        }
        return -1;
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public Card getCardById(String str) {
        List<Card> groups = getGroups();
        int size = groups.size();
        for (int i = 0; i < size; i++) {
            Card card = groups.get(i);
            if (str.equals(card.getId())) {
                return card;
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public Range<Integer> getCardRange(String str) {
        List<Card> groups = getGroups();
        int size = groups.size();
        for (int i = 0; i < size; i++) {
            Card card = groups.get(i);
            if (str.equals(card.getId())) {
                return getCardRangeForCard(card);
            }
        }
        return Range.create(0, 0);
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public String getCardStringType(Card card) {
        return card.getStringType();
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public String getCellTypeFromItemType(int i) {
        if (this.typeIdList.indexOfKey(i) >= 0) {
            return this.typeIdList.get(i);
        }
        throw new IllegalStateException("Can not found item.type for viewType: " + i);
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public int getItemType(BaseCell baseCell) {
        if (TextUtils.isEmpty(baseCell.getTypeKey())) {
            String str = baseCell.getStringType() + 0;
            if (!this.typeToIdMap.containsKey(str)) {
                int andIncrement = this.atomicTypeId.getAndIncrement();
                this.typeToIdMap.put(str, Integer.valueOf(andIncrement));
                this.typeIdList.put(andIncrement, baseCell.getStringType());
            }
            return this.typeToIdMap.get(str).intValue();
        }
        String str2 = baseCell.getTypeKey() + 0;
        if (!this.typeToIdMap.containsKey(str2)) {
            int andIncrement2 = this.atomicTypeId.getAndIncrement();
            this.typeToIdMap.put(str2, Integer.valueOf(andIncrement2));
            this.typeIdList.put(andIncrement2, baseCell.getStringType());
        }
        return this.typeToIdMap.get(str2).intValue();
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public List<BaseCell> getItems(Card card) {
        if (card.getMCells().isEmpty()) {
            return null;
        }
        return new LinkedList(card.getMCells());
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public void insertBatchComponents(int i, List<? extends Card> list) {
        int iIntValue;
        int i2;
        int i3;
        int i4 = i;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (i4 < 0 || i4 >= this.mCardRanges.size()) {
                arrayList.addAll(this.mCardRanges);
                if (this.mCardRanges.size() > 0) {
                    ArrayList<Pair<Range<Integer>, C>> arrayList3 = this.mCardRanges;
                    iIntValue = ((Integer) ((Range) ((Pair) arrayList3.get(arrayList3.size() - 1)).first).getUpper()).intValue();
                } else {
                    iIntValue = 0;
                }
                int size = list.size();
                int i5 = iIntValue;
                i2 = 0;
                for (int i6 = 0; i6 < size; i6++) {
                    Card card = list.get(i6);
                    int size2 = card.getCells().size();
                    i2 += size2;
                    Integer numValueOf = Integer.valueOf(i5);
                    i5 += size2;
                    arrayList.add(new Pair(Range.create(numValueOf, Integer.valueOf(i5)), card));
                    arrayList2.addAll(card.getCells());
                }
            } else {
                int size3 = this.mCardRanges.size();
                int i7 = 0;
                i2 = 0;
                iIntValue = 0;
                int i8 = 0;
                while (i7 < size3) {
                    Pair pair = (Pair) this.mCardRanges.get(i7);
                    int iIntValue2 = ((Integer) ((Range) pair.first).getLower()).intValue();
                    int iIntValue3 = ((Integer) ((Range) pair.first).getUpper()).intValue();
                    if (i7 < i4) {
                        arrayList.add(pair);
                        i3 = size3;
                    } else if (i7 == i4) {
                        int size4 = list.size();
                        int i9 = 0;
                        while (i9 < size4) {
                            Card card2 = list.get(i9);
                            int size5 = card2.getCells().size();
                            i2 += size5;
                            Integer numValueOf2 = Integer.valueOf(i8);
                            i8 += size5;
                            arrayList.add(new Pair(Range.create(numValueOf2, Integer.valueOf(i8)), card2));
                            arrayList2.addAll(card2.getCells());
                            i9++;
                            size3 = size3;
                        }
                        i3 = size3;
                        iIntValue3 += i2;
                        arrayList.add(new Pair(Range.create(Integer.valueOf(iIntValue2 + i2), Integer.valueOf(iIntValue3)), (Card) pair.second));
                        iIntValue = iIntValue2;
                    } else {
                        i3 = size3;
                        arrayList.add(new Pair(Range.create(Integer.valueOf(iIntValue2 + i2), Integer.valueOf(iIntValue3 + i2)), (Card) pair.second));
                    }
                    i8 = iIntValue3;
                    i7++;
                    i4 = i;
                    size3 = i3;
                }
            }
            int size6 = list.size();
            for (int i10 = 0; i10 < size6; i10++) {
                Card card3 = list.get(i10);
                if (card3 != null) {
                    card3.added();
                }
            }
            this.mCardRanges.clear();
            this.mCardRanges.addAll(arrayList);
            this.mData.addAll(iIntValue, arrayList2);
            notifyItemRangeInserted(iIntValue, i2);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public void insertComponents(int i, List<? extends BaseCell> list) {
        if (this.mData.size() <= 0 || list == null || list.isEmpty() || i < 0) {
            return;
        }
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int size2 = this.mCardRanges.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Pair pair = (Pair) this.mCardRanges.get(i2);
            Integer num = (Integer) ((Range) pair.first).getLower();
            int iIntValue = num.intValue();
            int iIntValue2 = ((Integer) ((Range) pair.first).getUpper()).intValue();
            if (iIntValue2 < i) {
                arrayList.add(pair);
            } else if (iIntValue <= i && i < iIntValue2) {
                arrayList.add(new Pair(Range.create(num, Integer.valueOf(iIntValue2 + size)), (Card) pair.second));
            } else if (i <= iIntValue) {
                arrayList.add(new Pair(Range.create(Integer.valueOf(iIntValue + size), Integer.valueOf(iIntValue2 + size)), (Card) pair.second));
            }
        }
        this.mCardRanges.clear();
        this.mCardRanges.addAll(arrayList);
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            BaseCell baseCell = list.get(i3);
            if (baseCell != null) {
                baseCell.added();
            }
        }
        for (int i4 = 0; i4 < size; i4++) {
            int i5 = i + i4;
            if (i5 < this.mData.size()) {
                this.mData.add(i5, (B) ((BaseCell) list.get(i4)));
            } else {
                this.mData.add((B) ((BaseCell) list.get(i4)));
            }
        }
        notifyItemRangeInserted(i, size);
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((BinderViewHolder<BaseCell, ? extends View>) viewHolder, i);
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public void onBindViewHolder(BinderViewHolder<BaseCell, ? extends View> binderViewHolder, @SuppressLint({"RecyclerView"}) int i) {
        super.onBindViewHolder((BinderViewHolder) binderViewHolder, i);
        int iFindCardIndexFor = findCardIndexFor(i);
        if (iFindCardIndexFor >= 0) {
            Pair pair = (Pair) this.mCardRanges.get(iFindCardIndexFor);
            Card card = (Card) pair.second;
            int iIntValue = i - ((Integer) ((Range) pair.first).getLower()).intValue();
            int i2 = this.mLastBindPosition;
            card.onBindCell(iIntValue, i, i2 < 0 || i2 < i);
        }
        this.mLastBindPosition = i;
    }

    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public void removeComponent(int i) {
        if (i < 0 || i >= this.mData.size()) {
            return;
        }
        removeComponent((BaseCell) this.mData.get(i));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public void removeComponent(BaseCell baseCell) {
        int positionByItem = getPositionByItem(baseCell);
        if (baseCell == null || positionByItem < 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.mCardRanges.size();
        for (int i = 0; i < size; i++) {
            Pair pair = (Pair) this.mCardRanges.get(i);
            Integer num = (Integer) ((Range) pair.first).getLower();
            int iIntValue = num.intValue();
            int iIntValue2 = ((Integer) ((Range) pair.first).getUpper()).intValue();
            if (iIntValue2 < positionByItem) {
                arrayList.add(pair);
            } else if (iIntValue > positionByItem || positionByItem >= iIntValue2) {
                if (positionByItem <= iIntValue) {
                    arrayList.add(new Pair(Range.create(Integer.valueOf(iIntValue - 1), Integer.valueOf(iIntValue2 - 1)), (Card) pair.second));
                }
            } else if ((iIntValue2 - iIntValue) - 1 > 0) {
                arrayList.add(new Pair(Range.create(num, Integer.valueOf(iIntValue2 - 1)), (Card) pair.second));
            }
        }
        baseCell.removed();
        this.mCardRanges.clear();
        this.mCardRanges.addAll(arrayList);
        this.mData.remove(baseCell);
        notifyItemRemoved(positionByItem);
        notifyItemRangeChanged(positionByItem, this.mLayoutManager.findLastVisibleItemPosition() - positionByItem);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public void removeComponents(Card card) {
        if (card != null) {
            ArrayList arrayList = new ArrayList();
            int iFindCardIndexForCard = findCardIndexForCard(card);
            int size = this.mCardRanges.size();
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Pair pair = (Pair) this.mCardRanges.get(i3);
                int iIntValue = ((Integer) ((Range) pair.first).getLower()).intValue();
                int iIntValue2 = ((Integer) ((Range) pair.first).getUpper()).intValue();
                if (i3 < iFindCardIndexForCard) {
                    arrayList.add(pair);
                } else if (i3 == iFindCardIndexForCard) {
                    i = iIntValue;
                    i2 = iIntValue2 - iIntValue;
                } else {
                    arrayList.add(new Pair(Range.create(Integer.valueOf(iIntValue - i2), Integer.valueOf(iIntValue2 - i2)), (Card) pair.second));
                }
            }
            card.removed();
            this.mCardRanges.clear();
            this.mCardRanges.addAll(arrayList);
            this.mData.removeAll(card.getCells());
            notifyItemRangeRemoved(i, i2);
            notifyItemRangeChanged(i, this.mLayoutManager.findLastVisibleItemPosition() - i);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public void replaceComponent(Card card, Card card2) {
        if (card == null || card2 == null) {
            return;
        }
        List<BaseCell<? extends View>> cells = card.getCells();
        List<BaseCell<? extends View>> cells2 = card2.getCells();
        int iIndexOf = this.mData.indexOf(cells.get(0));
        if (iIndexOf >= 0) {
            ArrayList arrayList = new ArrayList();
            int size = this.mCardRanges.size();
            int size2 = 0;
            for (int i = 0; i < size; i++) {
                Pair pair = (Pair) this.mCardRanges.get(i);
                Integer num = (Integer) ((Range) pair.first).getLower();
                int iIntValue = num.intValue();
                int iIntValue2 = ((Integer) ((Range) pair.first).getUpper()).intValue();
                if (iIntValue2 < iIndexOf) {
                    arrayList.add(pair);
                } else if (iIntValue <= iIndexOf && iIndexOf < iIntValue2) {
                    size2 = cells2.size() - cells.size();
                    arrayList.add(new Pair(Range.create(num, Integer.valueOf(iIntValue2 + size2)), card2));
                } else if (iIndexOf <= iIntValue) {
                    arrayList.add(new Pair(Range.create(Integer.valueOf(iIntValue + size2), Integer.valueOf(iIntValue2 + size2)), (Card) pair.second));
                }
            }
            this.mCardRanges.clear();
            this.mCardRanges.addAll(arrayList);
            card.removed();
            card2.added();
            this.mData.removeAll(cells);
            this.mData.addAll(iIndexOf, cells2);
            notifyItemRangeChanged(iIndexOf, Math.max(cells.size(), cells2.size()));
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter
    public void replaceComponent(List<? extends BaseCell> list, List<? extends BaseCell> list2) {
        if (list == null || list2 == null || list.size() <= 0 || list2.size() <= 0) {
            return;
        }
        int iIndexOf = this.mData.indexOf(list.get(0));
        if (iIndexOf >= 0) {
            ArrayList arrayList = new ArrayList();
            int size = this.mCardRanges.size();
            int size2 = 0;
            for (int i = 0; i < size; i++) {
                Pair pair = (Pair) this.mCardRanges.get(i);
                Integer num = (Integer) ((Range) pair.first).getLower();
                int iIntValue = num.intValue();
                int iIntValue2 = ((Integer) ((Range) pair.first).getUpper()).intValue();
                if (iIntValue2 < iIndexOf) {
                    arrayList.add(pair);
                } else if (iIntValue <= iIndexOf && iIndexOf < iIntValue2) {
                    size2 = list2.size() - list.size();
                    arrayList.add(new Pair(Range.create(num, Integer.valueOf(iIntValue2 + size2)), (Card) pair.second));
                } else if (iIndexOf <= iIntValue) {
                    arrayList.add(new Pair(Range.create(Integer.valueOf(iIntValue + size2), Integer.valueOf(iIntValue2 + size2)), (Card) pair.second));
                }
            }
            this.mCardRanges.clear();
            this.mCardRanges.addAll(arrayList);
            int size3 = list.size();
            for (int i2 = 0; i2 < size3; i2++) {
                BaseCell baseCell = list.get(i2);
                if (baseCell != null) {
                    baseCell.removed();
                }
            }
            int size4 = list2.size();
            for (int i3 = 0; i3 < size4; i3++) {
                BaseCell baseCell2 = list2.get(i3);
                if (baseCell2 != null) {
                    baseCell2.added();
                }
            }
            this.mData.removeAll(list);
            this.mData.addAll(iIndexOf, list2);
            notifyItemRangeChanged(iIndexOf, Math.max(list.size(), list2.size()));
        }
    }
}
