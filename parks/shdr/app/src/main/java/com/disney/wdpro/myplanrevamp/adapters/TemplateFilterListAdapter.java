package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.myplanrevamp.databinding.TemplateFilterItemBinding;
import com.disney.wdpro.myplanrevamp.model.TagFilter;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000bJ \u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/TemplateFilterListAdapter;", "Lcom/disney/wdpro/support/adapter/ViewBindingBaseAdapter;", "Lcom/disney/wdpro/myplanrevamp/model/TagFilter;", "Lcom/disney/wdpro/myplanrevamp/databinding/TemplateFilterItemBinding;", "context", "Landroid/content/Context;", "dataList", "", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "onItemClick", "Lkotlin/Function1;", "", "setOnItemClickListener", "listener", "bindData", "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TemplateFilterListAdapter extends ViewBindingBaseAdapter<TagFilter, TemplateFilterItemBinding> {
    private final Context context;
    private Function1 onItemClick;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.adapters.TemplateFilterListAdapter$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, TemplateFilterItemBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/myplanrevamp/databinding/TemplateFilterItemBinding;", 0);
        }

        public final TemplateFilterItemBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return TemplateFilterItemBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateFilterListAdapter(Context context, List<TagFilter> dataList) {
        super(context, AnonymousClass1.INSTANCE, dataList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void bindData$lambda$1$lambda$0(TemplateFilterListAdapter templateFilterListAdapter, TagFilter tagFilter, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Function1 function1 = templateFilterListAdapter.onItemClick;
        if (function1 != null) {
            function1.invoke(tagFilter);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter
    public void bindData(TemplateFilterItemBinding binding, final TagFilter item, int position) {
        Context context;
        int i;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = binding.filterTv;
        String value = item.getValue();
        if (value == null) {
            value = "";
        }
        textView.setText(value);
        TextView textView2 = binding.filterTv;
        if (item.getIsSelected()) {
            context = this.context;
            i = R.color.shdr_mulan_activate_blue;
        } else {
            context = this.context;
            i = R.color.shdr_mulan_gray_eighty;
        }
        textView2.setTextColor(context.getColor(i));
        binding.filterTv.setBackgroundResource(item.getIsSelected() ? com.disney.wdpro.myplanrevamp.R.drawable.template_filter_item_checked : com.disney.wdpro.myplanrevamp.R.drawable.template_filter_item_unchecked);
        binding.filterTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.TemplateFilterListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateFilterListAdapter.bindData$lambda$1$lambda$0(this.f$0, item, view);
            }
        });
    }

    public final void setOnItemClickListener(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onItemClick = listener;
    }
}
