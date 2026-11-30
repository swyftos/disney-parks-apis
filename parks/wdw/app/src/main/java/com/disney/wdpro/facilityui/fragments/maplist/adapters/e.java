package com.disney.wdpro.facilityui.fragments.maplist.adapters;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.views.HyperionButton;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.FinderMapListItem;
import so.MapPinCTA;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006:\u0001\u0019B\u0011\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010(J%\u0010,\u001a\u00020\u00142\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u0014\u0018\u00010)H\u0016¢\u0006\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u00100R\u0018\u00101\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R$\u00106\u001a\u0012\u0012\u0004\u0012\u00020403j\b\u0012\u0004\u0012\u000204`58\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00108R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00109R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010:R$\u0010;\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u0014\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/e;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/n;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/e$a;", "Lso/d;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/f;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l$a;", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "<init>", "(Lcom/disney/wdpro/commons/utils/l;)V", "Landroid/view/ViewGroup;", "parent", "m", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/e$a;", "holder", "item", "", "totalItems", "currentItemIndex", "", "f", "(Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/e$a;Lso/d;II)V", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;", "downloadImageDownloadListener", "a", "(Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;)V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "c", "(Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "", "isDisplayingForStack", "j", "(Z)V", "Lbp/a;", "mapBubbleCTAStyle", "l", "(Lbp/a;)V", "b", "()V", "Lkotlin/Function1;", "Lso/k;", "listener", "d", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "imageDownloadListener", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "downloadImages", "Ljava/util/HashSet;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Z", "Lbp/a;", "onItemClickListener", "Lkotlin/jvm/functions/Function1;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements n<a, FinderMapListItem>, f, o, l.a {

    @Nullable
    private ActionHandler actionHandler;

    @NotNull
    private final HashSet<String> downloadImages;

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @Nullable
    private o.a imageDownloadListener;
    private boolean isDisplayingForStack;

    @NotNull
    private bp.a mapBubbleCTAStyle;

    @Nullable
    private Function1<? super so.k, Unit> onItemClickListener;

    @Inject
    public e(@NotNull com.disney.wdpro.commons.utils.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.glueTextUtil = lVar;
        this.downloadImages = new HashSet<>();
        this.mapBubbleCTAStyle = bp.a.LEGACY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(e eVar, FinderMapListItem finderMapListItem, View view) {
        Function1<? super so.k, Unit> function1 = eVar.onItemClickListener;
        if (function1 != null) {
            function1.invoke(finderMapListItem);
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.o
    public void a(@Nullable o.a downloadImageDownloadListener) {
        this.imageDownloadListener = downloadImageDownloadListener;
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.o
    public void b() {
        this.downloadImages.clear();
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.f
    public void c(@Nullable ActionHandler actionHandler) {
        this.actionHandler = actionHandler;
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.l.a
    public void d(@Nullable Function1<? super so.k, Unit> listener) {
        this.onItemClickListener = listener;
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void i(@NotNull a holder, @NotNull final FinderMapListItem item, int totalItems, int currentItemIndex) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.h(item, this.downloadImages, this.imageDownloadListener, totalItems, currentItemIndex);
        if (this.onItemClickListener != null) {
            ((RecyclerView.g0) holder).itemView.setClickable(true);
            ((RecyclerView.g0) holder).itemView.setFocusable(true);
            ((RecyclerView.g0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.maplist.adapters.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    e.h(this.a, item, view);
                }
            });
        } else {
            ((RecyclerView.g0) holder).itemView.setOnClickListener(null);
            ((RecyclerView.g0) holder).itemView.setClickable(false);
            ((RecyclerView.g0) holder).itemView.setFocusable(false);
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public /* bridge */ void k(@NotNull a aVar, @NotNull FinderMapListItem finderMapListItem, @Nullable List<? extends Object> list, int i, int i2) {
        super.k(aVar, finderMapListItem, list, i, i2);
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    public void j(boolean isDisplayingForStack) {
        this.isDisplayingForStack = isDisplayingForStack;
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    public void l(@NotNull bp.a mapBubbleCTAStyle) {
        Intrinsics.checkNotNullParameter(mapBubbleCTAStyle, "mapBubbleCTAStyle");
        this.mapBubbleCTAStyle = mapBubbleCTAStyle;
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.n
    @NotNull
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.isDisplayingForStack ? m2.cell_finder_list : m2.cell_map_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate, this.glueTextUtil, this.actionHandler, this.isDisplayingForStack, this.mapBubbleCTAStyle);
    }

    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJy\u0010\u0019\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0011\u001a\u00020\b26\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00150\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJI\u0010%\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0017H\u0017¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u001eH\u0004¢\u0006\u0004\b'\u0010(J%\u0010+\u001a\u00020\u001e2\u0016\u0010*\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001e0)\"\u0004\u0018\u00010\u001e¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010:R$\u0010<\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010:\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0018\u0010A\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010:R\u0018\u0010B\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010:R\u0018\u0010C\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010:R\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010:R\u0018\u0010H\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010:R\u0018\u0010I\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010:R\u0018\u0010J\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010:R\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010N\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010S\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010:R\u0018\u0010T\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010MR$\u0010U\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z¨\u0006["}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/e$a;", "Lqf0/b;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "", "isDisplayingForStack", "Lbp/a;", "mapBubbleCTAStyle", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/commons/utils/l;Lcom/disney/wdpro/support/dashboard/ActionHandler;ZLbp/a;)V", "view", "Lso/l;", "cta", "isClickEnabled", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "configureCTA", "", "visibilityOnNull", "o", "(Landroid/view/View;Lso/l;Lcom/disney/wdpro/support/dashboard/ActionHandler;ZLkotlin/jvm/functions/Function2;I)V", "Lso/d;", "item", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "downloadImages", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;", "imageDownloadListener", "totalItems", "currentItemIndex", "h", "(Lso/d;Ljava/util/HashSet;Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;II)V", "m", "()Ljava/lang/String;", "", "args", "l", "([Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "getActionHandler", "()Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Z", "Lbp/a;", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "defaultImage", "Landroid/widget/TextView;", "title", "location", "getLocation", "()Landroid/widget/TextView;", "setLocation", "(Landroid/widget/TextView;)V", SelfEncodeViewModel.ENCODE_STATUS, "waitTime", "partySize", "Lcom/disney/wdpro/support/views/HyperionButton;", "hyperionActionButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "facilityFlagIcon", "facilityFlagLabel", "fastpassIcon", "fastpassLabel", "Landroid/view/ViewGroup;", "fastpassInfo", "Landroid/view/ViewGroup;", "divider", "Landroid/view/View;", "Landroid/widget/FrameLayout;", "imageContainer", "Landroid/widget/FrameLayout;", "actionButtonLabel", "actionButtonContainer", "listItem", "Lso/d;", "n", "()Lso/d;", "setListItem", "(Lso/d;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFinderMapDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderMapDelegateAdapter.kt\ncom/disney/wdpro/facilityui/fragments/maplist/adapters/FinderMapDelegateAdapter$FinderMapViewHolder\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,325:1\n14060#2,2:326\n*S KotlinDebug\n*F\n+ 1 FinderMapDelegateAdapter.kt\ncom/disney/wdpro/facilityui/fragments/maplist/adapters/FinderMapDelegateAdapter$FinderMapViewHolder\n*L\n269#1:326,2\n*E\n"})
    public static class a extends qf0.b {

        @Nullable
        private ViewGroup actionButtonContainer;

        @Nullable
        private TextView actionButtonLabel;

        @Nullable
        private final ActionHandler actionHandler;

        @Nullable
        private TextView defaultImage;

        @Nullable
        private View divider;

        @Nullable
        private TextView facilityFlagIcon;

        @Nullable
        private TextView facilityFlagLabel;

        @Nullable
        private TextView fastpassIcon;

        @Nullable
        private ViewGroup fastpassInfo;

        @Nullable
        private TextView fastpassLabel;

        @NotNull
        private final com.disney.wdpro.commons.utils.l glueTextUtil;

        @Nullable
        private HyperionButton hyperionActionButton;

        @Nullable
        private ImageView image;

        @Nullable
        private FrameLayout imageContainer;
        private final boolean isDisplayingForStack;

        @Nullable
        private FinderMapListItem listItem;

        @Nullable
        private TextView location;

        @NotNull
        private final bp.a mapBubbleCTAStyle;

        @Nullable
        private TextView partySize;

        @Nullable
        private TextView status;

        @Nullable
        private TextView title;

        @Nullable
        private TextView waitTime;

        /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.maplist.adapters.e$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class C0018a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[bp.a.values().length];
                try {
                    iArr[bp.a.HYPERION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/facilityui/fragments/maplist/adapters/e$a$b", "Lcom/squareup/picasso/Callback;", "", "onSuccess", "()V", "Ljava/lang/Exception;", "exception", "onError", "(Ljava/lang/Exception;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b implements Callback {
            final /* synthetic */ HashSet<String> $downloadImages;
            final /* synthetic */ o.a $imageDownloadListener;
            final /* synthetic */ String $thumbnailUrl;

            b(HashSet<String> hashSet, String str, o.a aVar) {
                this.$downloadImages = hashSet;
                this.$thumbnailUrl = str;
                this.$imageDownloadListener = aVar;
            }

            public void onError(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                TextView textView = a.this.defaultImage;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                ImageView imageView = a.this.image;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            }

            public void onSuccess() {
                TextView textView = a.this.defaultImage;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = a.this.image;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                if (this.$downloadImages.contains(this.$thumbnailUrl)) {
                    return;
                }
                this.$downloadImages.add(this.$thumbnailUrl);
                o.a aVar = this.$imageDownloadListener;
                if (aVar != null) {
                    aVar.a();
                }
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/maplist/adapters/e$a$c", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends com.disney.wdpro.support.views.n {
            final /* synthetic */ ActionHandler $actionHandler;
            final /* synthetic */ MapPinCTA $cta;

            c(ActionHandler actionHandler, MapPinCTA mapPinCTA) {
                this.$actionHandler = actionHandler;
                this.$cta = mapPinCTA;
            }

            public void onDebouncedClick(View v) {
                ActionHandler actionHandler = this.$actionHandler;
                if (actionHandler != null) {
                    actionHandler.handleAction(this.$cta.getAction(), this.$cta.e());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view, @NotNull com.disney.wdpro.commons.utils.l lVar, @Nullable ActionHandler actionHandler, boolean z, @NotNull bp.a aVar) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
            Intrinsics.checkNotNullParameter(aVar, "mapBubbleCTAStyle");
            this.glueTextUtil = lVar;
            this.actionHandler = actionHandler;
            this.isDisplayingForStack = z;
            this.mapBubbleCTAStyle = aVar;
            this.image = (ImageView) view.findViewById(k2.image);
            this.defaultImage = (TextView) view.findViewById(k2.default_image);
            this.title = (TextView) view.findViewById(k2.txt_title);
            this.location = (TextView) view.findViewById(k2.txt_location);
            HyperionButton hyperionButtonFindViewById = view.findViewById(k2.hyperion_action_button);
            ViewGroup viewGroup = null;
            if (hyperionButtonFindViewById != null) {
                hyperionButtonFindViewById.setVisibility(8);
            } else {
                hyperionButtonFindViewById = null;
            }
            this.hyperionActionButton = hyperionButtonFindViewById;
            this.status = (TextView) view.findViewById(k2.txt_status);
            this.waitTime = (TextView) view.findViewById(k2.txt_wait_time);
            this.partySize = (TextView) view.findViewById(k2.txt_party_size);
            this.facilityFlagIcon = (TextView) view.findViewById(k2.facility_flag_icon);
            this.facilityFlagLabel = (TextView) view.findViewById(k2.facility_flag_label);
            TextView textView = (TextView) view.findViewById(k2.fastpass_icon);
            this.fastpassIcon = textView;
            if (textView != null) {
                textView.setContentDescription(com.disney.wdpro.commons.utils.m.a(view.getContext().getString(o2.fastpass_accessibility_icon_voice_over)));
            }
            this.fastpassLabel = (TextView) view.findViewById(k2.fastpass_label);
            this.fastpassInfo = (ViewGroup) view.findViewById(k2.fastpass_info);
            this.divider = view.findViewById(k2.list_divider);
            this.imageContainer = (FrameLayout) view.findViewById(k2.image_container);
            this.actionButtonLabel = (TextView) view.findViewById(k2.action_button_label);
            ViewGroup viewGroup2 = (ViewGroup) view.findViewById(k2.action_button_container);
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
                viewGroup = viewGroup2;
            }
            this.actionButtonContainer = viewGroup;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit i(a aVar, View view, MapPinCTA mapPinCTA) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(mapPinCTA, "cta");
            ViewGroup viewGroup = aVar.actionButtonContainer;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            HyperionButton hyperionButton = aVar.hyperionActionButton;
            if (hyperionButton != null) {
                hyperionButton.setVisibility(0);
            }
            HyperionButton hyperionButton2 = view instanceof HyperionButton ? (HyperionButton) view : null;
            if (hyperionButton2 != null) {
                com.disney.wdpro.support.extensions.a.g(hyperionButton2, mapPinCTA.getLabel(), 0, 2, (Object) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit j(a aVar, View view, MapPinCTA mapPinCTA) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(mapPinCTA, "cta");
            HyperionButton hyperionButton = aVar.hyperionActionButton;
            if (hyperionButton != null) {
                hyperionButton.setVisibility(8);
            }
            ViewGroup viewGroup = aVar.actionButtonContainer;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            TextView textView = view instanceof TextView ? (TextView) view : null;
            if (textView != null) {
                com.disney.wdpro.support.extensions.a.g(textView, mapPinCTA.getLabel(), 0, 2, (Object) null);
                textView.setCompoundDrawablesWithIntrinsicBounds(mapPinCTA.getIconLeft() != null ? androidx.core.content.a.getDrawable(textView.getContext(), mapPinCTA.getIconLeft().intValue()) : null, (Drawable) null, mapPinCTA.getIconRight() != null ? androidx.core.content.a.getDrawable(textView.getContext(), mapPinCTA.getIconRight().intValue()) : null, (Drawable) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean k(FinderMapListItem finderMapListItem, a aVar, View view, MotionEvent motionEvent) {
            Map<String, String> mapE;
            MapPinCTA primaryCta;
            Function0<Unit> function0D;
            if (motionEvent.getActionMasked() == 1) {
                MapPinCTA primaryCta2 = finderMapListItem.getPrimaryCta();
                if (primaryCta2 != null && (mapE = primaryCta2.e()) != null && !mapE.containsKey("action") && (primaryCta = finderMapListItem.getPrimaryCta()) != null && (function0D = primaryCta.d()) != null) {
                    function0D.invoke();
                }
                ActionHandler actionHandler = aVar.actionHandler;
                if (actionHandler != null) {
                    MapPinCTA primaryCta3 = finderMapListItem.getPrimaryCta();
                    Action action = primaryCta3 != null ? primaryCta3.getAction() : null;
                    Intrinsics.checkNotNull(action);
                    MapPinCTA primaryCta4 = finderMapListItem.getPrimaryCta();
                    actionHandler.handleAction(action, primaryCta4 != null ? primaryCta4.e() : null);
                }
            }
            return true;
        }

        private final void o(View view, MapPinCTA cta, ActionHandler actionHandler, boolean isClickEnabled, Function2<? super View, ? super MapPinCTA, Unit> configureCTA, int visibilityOnNull) {
            if (view != null) {
                if (cta == null) {
                    view.setVisibility(visibilityOnNull);
                    return;
                }
                configureCTA.invoke(view, cta);
                if (isClickEnabled) {
                    view.setOnClickListener(new c(actionHandler, cta));
                }
            }
        }

        static /* synthetic */ void p(a aVar, View view, MapPinCTA mapPinCTA, ActionHandler actionHandler, boolean z, Function2 function2, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupAction");
            }
            if ((i2 & 8) != 0) {
                z = true;
            }
            boolean z2 = z;
            if ((i2 & 32) != 0) {
                i = 8;
            }
            aVar.o(view, mapPinCTA, actionHandler, z2, function2, i);
        }

        @Nullable
        public final TextView getLocation() {
            return this.location;
        }

        @SuppressLint({"ClickableViewAccessibility"})
        public void h(@NotNull final FinderMapListItem item, @NotNull HashSet<String> downloadImages, @Nullable o.a imageDownloadListener, int totalItems, int currentItemIndex) {
            Triple triple;
            ViewGroup viewGroup;
            TextPaint paint;
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(downloadImages, "downloadImages");
            TextView textView = this.title;
            if (textView != null && (paint = textView.getPaint()) != null) {
                paint.setFakeBoldText(true);
            }
            com.disney.wdpro.facilityui.adapters.d.r(this.title, item.getName());
            com.disney.wdpro.facilityui.adapters.d.r(this.location, item.getLocation());
            ImageView imageView = this.image;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.image;
            if (imageView2 != null) {
                imageView2.setImageDrawable(null);
            }
            TextView textView2 = this.defaultImage;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.defaultImage;
            if (textView3 != null) {
                textView3.setText(item.getIcon());
            }
            String thumbnailUrl = item.getThumbnailUrl();
            if (fb.m.b(thumbnailUrl)) {
                if (downloadImages.contains(thumbnailUrl)) {
                    TextView textView4 = this.defaultImage;
                    if (textView4 != null) {
                        textView4.setVisibility(8);
                    }
                    ImageView imageView3 = this.image;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    Picasso.get().load(thumbnailUrl).into(this.image);
                } else {
                    Picasso.get().load(thumbnailUrl).into(this.image, new b(downloadImages, thumbnailUrl, imageDownloadListener));
                }
            }
            com.disney.wdpro.facilityui.adapters.d.r(this.status, item.getStatus());
            com.disney.wdpro.facilityui.adapters.d.r(this.waitTime, item.getWaitTime());
            com.disney.wdpro.facilityui.adapters.d.r(this.partySize, item.getPartySize());
            com.disney.wdpro.facilityui.adapters.d.r(this.facilityFlagIcon, item.getFacilityIcon());
            com.disney.wdpro.facilityui.adapters.d.r(this.facilityFlagLabel, item.getFacetStatus());
            com.disney.wdpro.facilityui.adapters.d.r(this.fastpassIcon, item.getFastPassIcon());
            com.disney.wdpro.facilityui.adapters.d.r(this.fastpassLabel, item.getFastPassLabel());
            if (item.getFastPassIcon() != null && item.getFastPassLabel() != null && (viewGroup = this.fastpassInfo) != null) {
                viewGroup.setVisibility(0);
            }
            if (C0018a.$EnumSwitchMapping$0[this.mapBubbleCTAStyle.ordinal()] == 1) {
                HyperionButton hyperionButton = this.hyperionActionButton;
                triple = new Triple(hyperionButton, hyperionButton, new Function2() { // from class: com.disney.wdpro.facilityui.fragments.maplist.adapters.b
                    public final Object invoke(Object obj, Object obj2) {
                        return e.a.i(this.a, (View) obj, (MapPinCTA) obj2);
                    }
                });
            } else {
                triple = new Triple(this.actionButtonContainer, this.actionButtonLabel, new Function2() { // from class: com.disney.wdpro.facilityui.fragments.maplist.adapters.c
                    public final Object invoke(Object obj, Object obj2) {
                        return e.a.j(this.a, (View) obj, (MapPinCTA) obj2);
                    }
                });
            }
            View view = (View) triple.component1();
            p(this, (TextView) triple.component2(), item.getPrimaryCta(), this.actionHandler, false, (Function2) triple.component3(), 0, 32, null);
            if (view != null) {
                view.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.maplist.adapters.d
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return e.a.k(item, this, view2, motionEvent);
                    }
                });
            }
            if (item.getPrimaryCta() == null) {
                if (view != null) {
                    view.setVisibility(8);
                }
            } else if (view != null) {
                view.setVisibility(0);
            }
            if (!this.isDisplayingForStack || currentItemIndex == totalItems - 1) {
                View view2 = this.divider;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            } else {
                View view3 = this.divider;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            }
            com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
            String string = ((RecyclerView.g0) this).itemView.getContext().getString(o2.cb_finder_list_adapter_position_in_list);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strC = lVar.c(string);
            View view4 = ((RecyclerView.g0) this).itemView;
            String name = item.getName();
            String location = item.getLocation();
            CharSequence accessibleStatusString = item.getAccessibleStatusString();
            String string2 = accessibleStatusString != null ? accessibleStatusString.toString() : null;
            CharSequence waitTime = item.getWaitTime();
            String string3 = waitTime != null ? waitTime.toString() : null;
            CharSequence facetStatus = item.getFacetStatus();
            String string4 = facetStatus != null ? facetStatus.toString() : null;
            CharSequence fastPassLabel = item.getFastPassLabel();
            String string5 = fastPassLabel != null ? fastPassLabel.toString() : null;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(strC, Arrays.copyOf(new Object[]{Integer.valueOf(currentItemIndex + 1), Integer.valueOf(totalItems)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            com.disney.wdpro.support.util.b.C(view4, new String[]{l(name, location, string2, string3, string4, string5, str, m())});
            this.listItem = item;
        }

        @NotNull
        public final String l(@NotNull String... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) this).itemView.getContext());
            for (String str : args) {
                if (str != null) {
                    dVar.m(str);
                }
            }
            String string = dVar.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @Nullable
        protected final String m() {
            com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
            String string = ((RecyclerView.g0) this).itemView.getContext().getString(o2.cb_accessibility_button_suffix);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return lVar.c(string);
        }

        @Nullable
        /* JADX INFO: renamed from: n, reason: from getter */
        public final FinderMapListItem getListItem() {
            return this.listItem;
        }

        public /* synthetic */ a(View view, com.disney.wdpro.commons.utils.l lVar, ActionHandler actionHandler, boolean z, bp.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(view, lVar, actionHandler, z, (i & 16) != 0 ? bp.a.LEGACY : aVar);
        }
    }
}
