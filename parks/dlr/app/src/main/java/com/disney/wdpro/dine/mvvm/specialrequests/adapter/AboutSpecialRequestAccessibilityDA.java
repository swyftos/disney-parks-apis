package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsRecyclerModel;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsRecyclerModel;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AboutSpecialRequestAccessibilityDA implements com.disney.wdpro.commons.adapter.a<AboutSpecialRequestsDA.ViewHolder, AboutSpecialRequestsRecyclerModel> {
    @Inject
    public AboutSpecialRequestAccessibilityDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull final AboutSpecialRequestsDA.ViewHolder holder, @NotNull AboutSpecialRequestsRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        androidx.core.view.a aVar = new androidx.core.view.a() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.adapter.AboutSpecialRequestAccessibilityDA$onBindViewHolderAccessibility$accessibilityDelegate$1
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                Context context = holder.getBinding().getRoot().getContext();
                com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(holder.getBinding().getRoot().getContext());
                AboutSpecialRequestsDA.ViewHolder viewHolder = holder;
                dVar.f(context.getString(R.string.dine_ui_about_special_req));
                dVar.f(context.getString(R.string.dine_accessibility_button));
                if (viewHolder.getBinding().devAboutSpecialRequests.j()) {
                    dVar.m(context.getString(R.string.dine_accessibility_add_on_new_expanded));
                } else {
                    dVar.m(context.getString(R.string.dine_accessibility_add_on_collapsed));
                }
                host.setContentDescription(dVar.toString());
            }
        };
        holder.getBinding().devAboutSpecialRequests.p(holder.getBinding().getRoot().getContext().getString(R.string.dine_ui_about_special_req), R.drawable.ic_det_arrow_down_blue, R.drawable.ic_det_arrow_up_blue, androidx.core.content.a.getColor(holder.getBinding().getRoot().getContext(), R.color.snowball_active_blue), LayoutInflater.from(holder.getBinding().getRoot().getContext()).inflate(R.layout.layout_dine_special_req_expanded, (ViewGroup) null, false), aVar);
    }
}
