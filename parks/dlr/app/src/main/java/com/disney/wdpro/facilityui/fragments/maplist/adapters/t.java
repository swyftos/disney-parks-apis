package com.disney.wdpro.facilityui.fragments.maplist.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.support.dashboard.ActionHandler;
import java.util.HashSet;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\t\b\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0011H\u0016¢\u0006\u0004\b \u0010\u0007R\u0018\u0010!\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020$0#j\b\u0012\u0004\u0012\u00020$`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010(R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/t;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/n;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/w;", "Lco/r;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/f;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "j", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/w;", "holder", "item", "", "totalItems", "currentItemIndex", "", "h", "(Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/w;Lco/r;II)V", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;", "downloadImageDownloadListener", "a", "(Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;)V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "f", "(Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "", "isDisplayingForStack", "d", "(Z)V", "b", "imageDownloadListener", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "downloadImages", "Ljava/util/HashSet;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Z", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class t implements n<w, co.r>, f, o {

    @Nullable
    private ActionHandler actionHandler;

    @NotNull
    private final HashSet<String> downloadImages = new HashSet<>();

    @Nullable
    private o.a imageDownloadListener;
    private boolean isDisplayingForStack;

    @Inject
    public t() {
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.o
    public void a(@Nullable o.a downloadImageDownloadListener) {
        this.imageDownloadListener = downloadImageDownloadListener;
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.o
    public void b() {
        this.downloadImages.clear();
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    public void d(boolean isDisplayingForStack) {
        this.isDisplayingForStack = isDisplayingForStack;
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.f
    public void f(@Nullable ActionHandler actionHandler) {
        this.actionHandler = actionHandler;
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    public /* bridge */ void g(@NotNull mo.a aVar) {
        super.g(aVar);
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(@NotNull w holder, @NotNull co.r item, int totalItems, int currentItemIndex) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.i(item);
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public /* bridge */ void e(@NotNull w wVar, @NotNull co.r rVar, @Nullable List<? extends Object> list, int i, int i2) {
        super.e(wVar, rVar, list, i, i2);
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    @NotNull
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public w onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(l2.cell_recommender_info_window_map_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new w(viewInflate, this.actionHandler, this.isDisplayingForStack, this.imageDownloadListener, this.downloadImages);
    }
}
