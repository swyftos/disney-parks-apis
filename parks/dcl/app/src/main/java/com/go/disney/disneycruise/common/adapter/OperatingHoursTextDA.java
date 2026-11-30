package com.go.disney.disneycruise.common.adapter;

import android.view.ViewGroup;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import com.go.disney.disneycruise.common.view.OperatingHoursText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: OperatingHoursTextDA.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/OperatingHoursTextDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/OperatingHoursTextDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/OperatingHoursTextRM;", "<init>", "()V", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OperatingHoursTextDA implements DelegateAdapter<ViewHolder, OperatingHoursTextRM> {
    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, OperatingHoursTextRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: OperatingHoursTextDA.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\u000eR\u0018\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/OperatingHoursTextDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/OperatingHoursTextRM;", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/OperatingHoursTextDA;Landroid/view/ViewGroup;)V", "operatingHourText", "Lcom/go/disney/disneycruise/common/view/OperatingHoursText;", "kotlin.jvm.PlatformType", "Lcom/go/disney/disneycruise/common/view/OperatingHoursText;", Bind.ELEMENT, "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ViewHolder extends LayoutViewHolder<OperatingHoursTextRM> {
        private final OperatingHoursText operatingHourText;
        final /* synthetic */ OperatingHoursTextDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(OperatingHoursTextDA operatingHoursTextDA, ViewGroup parent) {
            super(parent, R$layout.layout_operating_hours_text);
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.this$0 = operatingHoursTextDA;
            this.operatingHourText = (OperatingHoursText) this.itemView.findViewById(R$id.operatingHourText);
        }

        public void bind$dcl_commons_release(OperatingHoursTextRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.operatingHourText.setStartTimeAndEndTime(item.getValue(), item.getEndTime());
        }
    }
}
