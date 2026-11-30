package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.y0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/a;", "Lcom/disney/wdpro/facilityui/adapters/e;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/business/u;", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/v;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/business/u;Lcom/disney/wdpro/facilityui/business/v;Lcom/disney/wdpro/facilityui/fragments/y0;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/commons/utils/l;)V", "Lcom/disney/wdpro/facilityui/adapters/f;", "viewHolder", "", "position", "", "R", "(Lcom/disney/wdpro/facilityui/adapters/f;I)V", "", "M", "()Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public a(@NotNull Context context, @NotNull u uVar, @NotNull v vVar, @NotNull y0 y0Var, @NotNull LiveConfigurations liveConfigurations, @NotNull l lVar) {
        super(context, uVar, vVar, y0Var, liveConfigurations, lVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uVar, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(vVar, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
    }

    @Override // com.disney.wdpro.facilityui.adapters.e
    @NotNull
    protected String M() {
        return "";
    }

    @Override // com.disney.wdpro.facilityui.adapters.e
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull f viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.onBindViewHolder(viewHolder, position);
        viewHolder.imageContainer.setVisibility(8);
        ((RecyclerView.g0) viewHolder).itemView.setClickable(false);
        ((RecyclerView.g0) viewHolder).itemView.setImportantForAccessibility(1);
        ((RecyclerView.g0) viewHolder).itemView.setFocusable(true);
    }
}
