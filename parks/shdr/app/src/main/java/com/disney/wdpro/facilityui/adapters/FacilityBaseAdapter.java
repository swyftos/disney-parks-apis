package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u000f¢\u0006\u0004\b\u0015\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0006H&¢\u0006\u0004\b!\u0010\u0019J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\f¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R(\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u000eR\"\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010,R\"\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/FacilityBaseAdapter;", "T", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;", "Landroid/content/Context;", "context", "", "layoutRes", "", "data", "<init>", "(Landroid/content/Context;ILjava/util/List;)V", "", "setModels", "(Ljava/util/List;)V", "Lkotlin/Function1;", "clickListener", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "", "longClickListener", "setOnItemLongClickListener", "holderFacility", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onBindViewHolder", "(Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;", "getItemCount", "()I", "convert", "deletePositionData", "(I)V", "deleteAllData", "()V", "Landroid/content/Context;", "I", "Ljava/util/List;", "getData", "()Ljava/util/List;", "setData", "Lkotlin/jvm/functions/Function1;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FacilityBaseAdapter<T> extends RecyclerView.Adapter {
    private Function1 clickListener;
    private final Context context;
    private List<T> data;
    private final int layoutRes;
    private Function1 longClickListener;

    public FacilityBaseAdapter(Context context, int i, List<T> data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.context = context;
        this.layoutRes = i;
        this.data = data;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$0(FacilityBaseAdapter facilityBaseAdapter, int i, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Function1 function1 = facilityBaseAdapter.clickListener;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickListener");
            function1 = null;
        }
        function1.invoke(Integer.valueOf(i));
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$1(FacilityBaseAdapter facilityBaseAdapter, int i, View view) {
        Function1 function1 = facilityBaseAdapter.longClickListener;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("longClickListener");
            function1 = null;
        }
        return ((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue();
    }

    public abstract void convert(FacilityBaseHolder holderFacility, int position);

    public final void deleteAllData() {
        List<T> list = this.data;
        list.removeAll(list);
        notifyDataSetChanged();
    }

    public final void deletePositionData(int position) {
        if (position < 0 || position >= this.data.size()) {
            return;
        }
        List<T> list = this.data;
        list.remove(list.get(position));
        notifyDataSetChanged();
    }

    public final List<T> getData() {
        return this.data;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<T> list = this.data;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((FacilityBaseHolder) viewHolder, i);
    }

    public void onBindViewHolder(FacilityBaseHolder holderFacility, final int position) {
        Intrinsics.checkNotNullParameter(holderFacility, "holderFacility");
        convert(holderFacility, position);
        holderFacility.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacilityBaseAdapter.onBindViewHolder$lambda$0(this.f$0, position, view);
            }
        });
        holderFacility.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return FacilityBaseAdapter.onBindViewHolder$lambda$1(this.f$0, position, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public FacilityBaseHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.context).inflate(this.layoutRes, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new FacilityBaseHolder(viewInflate);
    }

    public final void setData(List<T> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }

    public final void setModels(List<T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        notifyDataSetChanged();
    }

    public final void setOnItemClickListener(Function1 clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.clickListener = clickListener;
    }

    public final void setOnItemLongClickListener(Function1 longClickListener) {
        Intrinsics.checkNotNullParameter(longClickListener, "longClickListener");
        this.longClickListener = longClickListener;
    }
}
