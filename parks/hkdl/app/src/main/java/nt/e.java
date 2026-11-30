package nt;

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
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.views.HyperionButton;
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
import ls.j2;
import ls.l2;
import ls.n2;
import ts.FinderMapListItem;
import ts.MapPinCTA;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006:\u0001=B\u0011\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010(J%\u0010,\u001a\u00020\u00142\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u0014\u0018\u00010)H\u0016¢\u0006\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u00100R\u0018\u00101\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R$\u00106\u001a\u0012\u0012\u0004\u0012\u00020403j\b\u0012\u0004\u0012\u000204`58\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00108R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00109R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010:R$\u0010;\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u0014\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lnt/e;", "Lnt/n;", "Lnt/e$a;", "Lts/d;", "Lnt/f;", "Lnt/o;", "Lnt/l$a;", "Lbp/l;", "glueTextUtil", "<init>", "(Lbp/l;)V", "Landroid/view/ViewGroup;", "parent", "m", "(Landroid/view/ViewGroup;)Lnt/e$a;", "holder", "item", "", "totalItems", "currentItemIndex", "", "j", "(Lnt/e$a;Lts/d;II)V", "Lnt/o$a;", "downloadImageDownloadListener", "c", "(Lnt/o$a;)V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "f", "(Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "", "isDisplayingForStack", "b", "(Z)V", "Lrt/a;", "mapBubbleCTAStyle", "h", "(Lrt/a;)V", "d", "()V", "Lkotlin/Function1;", "Lts/k;", "listener", "g", "(Lkotlin/jvm/functions/Function1;)V", "Lbp/l;", "getGlueTextUtil", "()Lbp/l;", "imageDownloadListener", "Lnt/o$a;", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "downloadImages", "Ljava/util/HashSet;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Z", "Lrt/a;", "onItemClickListener", "Lkotlin/jvm/functions/Function1;", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements n<a, FinderMapListItem>, f, o, l.a {
    private ActionHandler actionHandler;
    private final HashSet<String> downloadImages;
    private final bp.l glueTextUtil;
    private o.a imageDownloadListener;
    private boolean isDisplayingForStack;
    private rt.a mapBubbleCTAStyle;
    private Function1<? super ts.k, Unit> onItemClickListener;

    @Inject
    public e(bp.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.glueTextUtil = lVar;
        this.downloadImages = new HashSet<>();
        this.mapBubbleCTAStyle = rt.a.LEGACY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(e eVar, FinderMapListItem finderMapListItem, View view) {
        Function1<? super ts.k, Unit> function1 = eVar.onItemClickListener;
        if (function1 != null) {
            function1.invoke(finderMapListItem);
        }
    }

    @Override // nt.n
    public void b(boolean isDisplayingForStack) {
        this.isDisplayingForStack = isDisplayingForStack;
    }

    @Override // nt.o
    public void c(o.a downloadImageDownloadListener) {
        this.imageDownloadListener = downloadImageDownloadListener;
    }

    @Override // nt.o
    public void d() {
        this.downloadImages.clear();
    }

    @Override // nt.f
    public void f(ActionHandler actionHandler) {
        this.actionHandler = actionHandler;
    }

    @Override // nt.l.a
    public void g(Function1<? super ts.k, Unit> listener) {
        this.onItemClickListener = listener;
    }

    @Override // nt.n
    public void h(rt.a mapBubbleCTAStyle) {
        Intrinsics.checkNotNullParameter(mapBubbleCTAStyle, "mapBubbleCTAStyle");
        this.mapBubbleCTAStyle = mapBubbleCTAStyle;
    }

    @Override // nt.n
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void a(a holder, final FinderMapListItem item, int totalItems, int currentItemIndex) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.k(item, this.downloadImages, this.imageDownloadListener, totalItems, currentItemIndex);
        if (this.onItemClickListener != null) {
            ((RecyclerView.f0) holder).itemView.setClickable(true);
            ((RecyclerView.f0) holder).itemView.setFocusable(true);
            ((RecyclerView.f0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: nt.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    e.l(this.a, item, view);
                }
            });
        } else {
            ((RecyclerView.f0) holder).itemView.setOnClickListener(null);
            ((RecyclerView.f0) holder).itemView.setClickable(false);
            ((RecyclerView.f0) holder).itemView.setFocusable(false);
        }
    }

    @Override // nt.n
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public /* bridge */ void e(a aVar, FinderMapListItem finderMapListItem, List<? extends Object> list, int i, int i2) {
        super.e(aVar, finderMapListItem, list, i, i2);
    }

    @Override // nt.n
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.isDisplayingForStack ? l2.cell_finder_list : l2.cell_map_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate, this.glueTextUtil, this.actionHandler, this.isDisplayingForStack, this.mapBubbleCTAStyle);
    }

    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJy\u0010\u0019\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0011\u001a\u00020\b26\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00150\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJI\u0010%\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0017H\u0017¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u001eH\u0004¢\u0006\u0004\b'\u0010(J%\u0010+\u001a\u00020\u001e2\u0016\u0010*\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001e0)\"\u0004\u0018\u00010\u001e¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010:R$\u0010<\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010:\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0018\u0010A\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010:R\u0018\u0010B\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010:R\u0018\u0010C\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010:R\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010:R\u0018\u0010H\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010:R\u0018\u0010I\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010:R\u0018\u0010J\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010:R\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010N\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010S\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010:R\u0018\u0010T\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010MR$\u0010U\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z¨\u0006["}, d2 = {"Lnt/e$a;", "Lcf0/b;", "Landroid/view/View;", "itemView", "Lbp/l;", "glueTextUtil", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "", "isDisplayingForStack", "Lrt/a;", "mapBubbleCTAStyle", "<init>", "(Landroid/view/View;Lbp/l;Lcom/disney/wdpro/support/dashboard/ActionHandler;ZLrt/a;)V", "view", "Lts/l;", "cta", "isClickEnabled", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "configureCTA", "", "visibilityOnNull", "s", "(Landroid/view/View;Lts/l;Lcom/disney/wdpro/support/dashboard/ActionHandler;ZLkotlin/jvm/functions/Function2;I)V", "Lts/d;", "item", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "downloadImages", "Lnt/o$a;", "imageDownloadListener", "totalItems", "currentItemIndex", "k", "(Lts/d;Ljava/util/HashSet;Lnt/o$a;II)V", "p", "()Ljava/lang/String;", "", "args", "o", "([Ljava/lang/String;)Ljava/lang/String;", "Lbp/l;", "getGlueTextUtil", "()Lbp/l;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "getActionHandler", "()Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Z", "Lrt/a;", "Landroid/widget/ImageView;", HKDLProfileWebServices.WEB_MESSAGE_PARAM_IMAGE, "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "defaultImage", "Landroid/widget/TextView;", "title", "location", "r", "()Landroid/widget/TextView;", "setLocation", "(Landroid/widget/TextView;)V", UXProxyConstants.SemanticAction.STATUS_KEY, "waitTime", "partySize", "Lcom/disney/wdpro/support/views/HyperionButton;", "hyperionActionButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "facilityFlagIcon", "facilityFlagLabel", "fastpassIcon", "fastpassLabel", "Landroid/view/ViewGroup;", "fastpassInfo", "Landroid/view/ViewGroup;", "divider", "Landroid/view/View;", "Landroid/widget/FrameLayout;", "imageContainer", "Landroid/widget/FrameLayout;", "actionButtonLabel", "actionButtonContainer", "listItem", "Lts/d;", "q", "()Lts/d;", "setListItem", "(Lts/d;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFinderMapDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderMapDelegateAdapter.kt\ncom/disney/wdpro/facilityui/fragments/maplist/adapters/FinderMapDelegateAdapter$FinderMapViewHolder\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,325:1\n14060#2,2:326\n*S KotlinDebug\n*F\n+ 1 FinderMapDelegateAdapter.kt\ncom/disney/wdpro/facilityui/fragments/maplist/adapters/FinderMapDelegateAdapter$FinderMapViewHolder\n*L\n269#1:326,2\n*E\n"})
    public static class a extends cf0.b {
        private ViewGroup actionButtonContainer;
        private TextView actionButtonLabel;
        private final ActionHandler actionHandler;
        private TextView defaultImage;
        private View divider;
        private TextView facilityFlagIcon;
        private TextView facilityFlagLabel;
        private TextView fastpassIcon;
        private ViewGroup fastpassInfo;
        private TextView fastpassLabel;
        private final bp.l glueTextUtil;
        private HyperionButton hyperionActionButton;
        private ImageView image;
        private FrameLayout imageContainer;
        private final boolean isDisplayingForStack;
        private FinderMapListItem listItem;
        private TextView location;
        private final rt.a mapBubbleCTAStyle;
        private TextView partySize;
        private TextView status;
        private TextView title;
        private TextView waitTime;

        /* JADX INFO: renamed from: nt.e$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class C0106a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[rt.a.values().length];
                try {
                    iArr[rt.a.HYPERION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"nt/e$a$b", "Lcom/squareup/picasso/e;", "", "onSuccess", "()V", "Ljava/lang/Exception;", "exception", "onError", "(Ljava/lang/Exception;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b implements com.squareup.picasso.e {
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

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"nt/e$a$c", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "", "onDebouncedClick", "(Landroid/view/View;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        public a(View view, bp.l lVar, ActionHandler actionHandler, boolean z, rt.a aVar) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
            Intrinsics.checkNotNullParameter(aVar, "mapBubbleCTAStyle");
            this.glueTextUtil = lVar;
            this.actionHandler = actionHandler;
            this.isDisplayingForStack = z;
            this.mapBubbleCTAStyle = aVar;
            this.image = (ImageView) view.findViewById(j2.image);
            this.defaultImage = (TextView) view.findViewById(j2.default_image);
            this.title = (TextView) view.findViewById(j2.txt_title);
            this.location = (TextView) view.findViewById(j2.txt_location);
            HyperionButton hyperionButtonFindViewById = view.findViewById(j2.hyperion_action_button);
            ViewGroup viewGroup = null;
            if (hyperionButtonFindViewById != null) {
                hyperionButtonFindViewById.setVisibility(8);
            } else {
                hyperionButtonFindViewById = null;
            }
            this.hyperionActionButton = hyperionButtonFindViewById;
            this.status = (TextView) view.findViewById(j2.txt_status);
            this.waitTime = (TextView) view.findViewById(j2.txt_wait_time);
            this.partySize = (TextView) view.findViewById(j2.txt_party_size);
            this.facilityFlagIcon = (TextView) view.findViewById(j2.facility_flag_icon);
            this.facilityFlagLabel = (TextView) view.findViewById(j2.facility_flag_label);
            TextView textView = (TextView) view.findViewById(j2.fastpass_icon);
            this.fastpassIcon = textView;
            if (textView != null) {
                textView.setContentDescription(bp.m.a(view.getContext().getString(n2.fastpass_accessibility_icon_voice_over)));
            }
            this.fastpassLabel = (TextView) view.findViewById(j2.fastpass_label);
            this.fastpassInfo = (ViewGroup) view.findViewById(j2.fastpass_info);
            this.divider = view.findViewById(j2.list_divider);
            this.imageContainer = (FrameLayout) view.findViewById(j2.image_container);
            this.actionButtonLabel = (TextView) view.findViewById(j2.action_button_label);
            ViewGroup viewGroup2 = (ViewGroup) view.findViewById(j2.action_button_container);
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
                viewGroup = viewGroup2;
            }
            this.actionButtonContainer = viewGroup;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit l(a aVar, View view, MapPinCTA mapPinCTA) {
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
                d80.a.g(hyperionButton2, mapPinCTA.getLabel(), 0, 2, (Object) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit m(a aVar, View view, MapPinCTA mapPinCTA) {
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
                d80.a.g(textView, mapPinCTA.getLabel(), 0, 2, (Object) null);
                textView.setCompoundDrawablesWithIntrinsicBounds(mapPinCTA.getIconLeft() != null ? androidx.core.content.a.getDrawable(textView.getContext(), mapPinCTA.getIconLeft().intValue()) : null, (Drawable) null, mapPinCTA.getIconRight() != null ? androidx.core.content.a.getDrawable(textView.getContext(), mapPinCTA.getIconRight().intValue()) : null, (Drawable) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean n(FinderMapListItem finderMapListItem, a aVar, View view, MotionEvent motionEvent) {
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

        private final void s(View view, MapPinCTA cta, ActionHandler actionHandler, boolean isClickEnabled, Function2<? super View, ? super MapPinCTA, Unit> configureCTA, int visibilityOnNull) {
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

        static /* synthetic */ void t(a aVar, View view, MapPinCTA mapPinCTA, ActionHandler actionHandler, boolean z, Function2 function2, int i, int i2, Object obj) {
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
            aVar.s(view, mapPinCTA, actionHandler, z2, function2, i);
        }

        @SuppressLint({"ClickableViewAccessibility"})
        public void k(final FinderMapListItem item, HashSet<String> downloadImages, o.a imageDownloadListener, int totalItems, int currentItemIndex) {
            Triple triple;
            ViewGroup viewGroup;
            TextPaint paint;
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(downloadImages, "downloadImages");
            TextView textView = this.title;
            if (textView != null && (paint = textView.getPaint()) != null) {
                paint.setFakeBoldText(true);
            }
            ns.d.r(this.title, item.getName());
            ns.d.r(this.location, item.getLocation());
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
            if (ya.m.b(thumbnailUrl)) {
                if (downloadImages.contains(thumbnailUrl)) {
                    TextView textView4 = this.defaultImage;
                    if (textView4 != null) {
                        textView4.setVisibility(8);
                    }
                    ImageView imageView3 = this.image;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    com.squareup.picasso.v.h().l(thumbnailUrl).i(this.image);
                } else {
                    com.squareup.picasso.v.h().l(thumbnailUrl).j(this.image, new b(downloadImages, thumbnailUrl, imageDownloadListener));
                }
            }
            ns.d.r(this.status, item.getStatus());
            ns.d.r(this.waitTime, item.getWaitTime());
            ns.d.r(this.partySize, item.getPartySize());
            ns.d.r(this.facilityFlagIcon, item.getFacilityIcon());
            ns.d.r(this.facilityFlagLabel, item.getFacetStatus());
            ns.d.r(this.fastpassIcon, item.getFastPassIcon());
            ns.d.r(this.fastpassLabel, item.getFastPassLabel());
            if (item.getFastPassIcon() != null && item.getFastPassLabel() != null && (viewGroup = this.fastpassInfo) != null) {
                viewGroup.setVisibility(0);
            }
            if (C0106a.$EnumSwitchMapping$0[this.mapBubbleCTAStyle.ordinal()] == 1) {
                HyperionButton hyperionButton = this.hyperionActionButton;
                triple = new Triple(hyperionButton, hyperionButton, new Function2() { // from class: nt.b
                    public final Object invoke(Object obj, Object obj2) {
                        return e.a.l(this.a, (View) obj, (MapPinCTA) obj2);
                    }
                });
            } else {
                triple = new Triple(this.actionButtonContainer, this.actionButtonLabel, new Function2() { // from class: nt.c
                    public final Object invoke(Object obj, Object obj2) {
                        return e.a.m(this.a, (View) obj, (MapPinCTA) obj2);
                    }
                });
            }
            View view = (View) triple.component1();
            t(this, (TextView) triple.component2(), item.getPrimaryCta(), this.actionHandler, false, (Function2) triple.component3(), 0, 32, null);
            if (view != null) {
                view.setOnTouchListener(new View.OnTouchListener() { // from class: nt.d
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return e.a.n(item, this, view2, motionEvent);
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
            bp.l lVar = this.glueTextUtil;
            String string = ((RecyclerView.f0) this).itemView.getContext().getString(n2.cb_finder_list_adapter_position_in_list);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strC = lVar.c(string);
            View view4 = ((RecyclerView.f0) this).itemView;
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
            v80.b.r(view4, new String[]{o(name, location, string2, string3, string4, string5, str, p())});
            this.listItem = item;
        }

        public final String o(String... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            k70.d dVar = new k70.d(((RecyclerView.f0) this).itemView.getContext());
            for (String str : args) {
                if (str != null) {
                    dVar.l(str);
                }
            }
            String string = dVar.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        protected final String p() {
            bp.l lVar = this.glueTextUtil;
            String string = ((RecyclerView.f0) this).itemView.getContext().getString(n2.cb_accessibility_button_suffix);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return lVar.c(string);
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final FinderMapListItem getListItem() {
            return this.listItem;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final TextView getLocation() {
            return this.location;
        }

        public /* synthetic */ a(View view, bp.l lVar, ActionHandler actionHandler, boolean z, rt.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(view, lVar, actionHandler, z, (i & 16) != 0 ? rt.a.LEGACY : aVar);
        }
    }
}
