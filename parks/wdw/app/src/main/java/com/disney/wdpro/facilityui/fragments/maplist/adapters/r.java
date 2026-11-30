package com.disney.wdpro.facilityui.fragments.maplist.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.facilityui.m2;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.SectionHeaderListItem;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/r;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/n;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/s;", "Lso/s;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "c", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/s;", "holder", "item", "", "totalItems", "currentItemIndex", "", "a", "(Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/s;Lso/s;II)V", "", "isDisplayingForStack", "j", "(Z)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r implements n<s, SectionHeaderListItem> {
    @Inject
    public r() {
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void i(@NotNull s holder, @NotNull SectionHeaderListItem item, int totalItems, int currentItemIndex) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.c(item);
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public /* bridge */ void k(@NotNull s sVar, @NotNull SectionHeaderListItem sectionHeaderListItem, @Nullable List<? extends Object> list, int i, int i2) {
        super.k(sVar, sectionHeaderListItem, list, i, i2);
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public s onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(m2.map_list_section_header, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new s(viewInflate);
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    public void j(boolean isDisplayingForStack) {
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    public /* bridge */ void l(@NotNull bp.a aVar) {
        super.l(aVar);
    }
}
