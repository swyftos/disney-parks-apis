package com.disney.wdpro.myplanrevamp.viewmodels;

import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.model.TagFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0015\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0006\u0010\u0016\u001a\u00020\u0011J\u0006\u0010\u0017\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\bR\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/TemplateFilterViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "<init>", "()V", "_templateFilterList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/myplanrevamp/model/TagFilter;", "templateFilterList", "Landroidx/lifecycle/LiveData;", "getTemplateFilterList", "()Landroidx/lifecycle/LiveData;", "_filterComplete", "filterComplete", "getFilterComplete", "_filterReset", "", "filterReset", "getFilterReset", "tagFilterList", "initData", "setFilterReset", "setFilterComplete", "selectedTagItem", "selectedTagFilter", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TemplateFilterViewModel extends ViewModel implements LifecycleObserver {
    private final MutableLiveData _filterComplete;
    private final MutableLiveData _filterReset;
    private final MutableLiveData _templateFilterList;
    private final LiveData filterComplete;
    private final LiveData filterReset;
    private List<TagFilter> tagFilterList;
    private final LiveData templateFilterList;

    @Inject
    public TemplateFilterViewModel() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._templateFilterList = mutableLiveData;
        this.templateFilterList = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._filterComplete = mutableLiveData2;
        this.filterComplete = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this._filterReset = mutableLiveData3;
        this.filterReset = mutableLiveData3;
    }

    public final LiveData getFilterComplete() {
        return this.filterComplete;
    }

    public final LiveData getFilterReset() {
        return this.filterReset;
    }

    public final LiveData getTemplateFilterList() {
        return this.templateFilterList;
    }

    public final void initData(List<TagFilter> tagFilterList) {
        Intrinsics.checkNotNullParameter(tagFilterList, "tagFilterList");
        this.tagFilterList = tagFilterList;
    }

    public final void selectedTagItem(TagFilter selectedTagFilter) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(selectedTagFilter, "selectedTagFilter");
        List<TagFilter> list = this.tagFilterList;
        if (list != null) {
            List<TagFilter> list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (TagFilter tagFilter : list2) {
                tagFilter.setSelected(selectedTagFilter == tagFilter);
                arrayList.add(tagFilter);
            }
        } else {
            arrayList = null;
        }
        this._templateFilterList.setValue(arrayList);
    }

    public final void setFilterComplete() {
        List<TagFilter> list = this.tagFilterList;
        Object obj = null;
        if (list != null) {
            for (Object obj2 : list) {
                if (((TagFilter) obj2).getIsSelected()) {
                    obj = obj2;
                    break;
                }
            }
            obj = (TagFilter) obj;
        }
        if (obj != null) {
            this._filterComplete.setValue(obj);
        } else {
            this._filterReset.setValue(Unit.INSTANCE);
        }
    }

    public final void setFilterReset() {
        List<TagFilter> list = this.tagFilterList;
        if (list != null) {
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((TagFilter) it.next()).setSelected(false);
                }
            }
            this._templateFilterList.setValue(this.tagFilterList);
        }
        this._filterReset.setValue(Unit.INSTANCE);
    }
}
