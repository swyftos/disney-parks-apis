package com.disney.wdpro.support.dashboard.module.onboarding;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import androidx.recyclerview.widget.v;
import com.disney.wdpro.commons.utils.x;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.utils.Constants;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ModelsKt;
import com.disney.wdpro.support.dashboard.OnboardingCardViewItem;
import com.disney.wdpro.support.dashboard.OnboardingItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.views.n;
import h70.c;
import h70.e;
import h70.f;
import h70.g;
import h70.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import l4.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u0000 S2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004TUVSB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\u00020\f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010,J1\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0/2\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u00010-H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b2\u00103J\u001d\u00105\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00104\u001a\u00020\n¢\u0006\u0004\b5\u00106R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00107R\u0018\u00109\u001a\u000608R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u0010¨\u0006W"}, d2 = {"Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/OnboardingCardViewItem;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "cardViewItem", "", "position", "", "setSelectedItemId", "(Lcom/disney/wdpro/support/dashboard/OnboardingCardViewItem;I)V", "getCurrentPos", "()I", "Landroid/content/Context;", "context", "res", "count", "Landroid/widget/ImageView;", "buildScrollbarSegment", "(Landroid/content/Context;II)Landroid/widget/ImageView;", "currentPos", "syncPaginator", "(I)V", "", "itemId", "findItemIndex", "(Ljava/lang/String;)I", "index", "findItemId", "(I)Ljava/lang/String;", "startPos", "skipPos", "findFirstItemNotOptedIn", "(II)I", "", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "items", "loadGradients", "(Ljava/util/List;)V", "lockHeightToTallestPage", "()V", "", "ctaAnalytics", "", "buildAnalyticMap", "(Ljava/util/Map;)Ljava/util/Map;", "bind", "(Lcom/disney/wdpro/support/dashboard/OnboardingCardViewItem;)V", "itemCount", "onItemSelected", "(II)V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$OnboardingItemAdapter;", "adapter", "Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$OnboardingItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", "rclrItems", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/LinearLayout;", "paginator", "Landroid/widget/LinearLayout;", "Landroidx/recyclerview/widget/v;", "snapper", "Landroidx/recyclerview/widget/v;", "onboardingCardViewItem", "Lcom/disney/wdpro/support/dashboard/OnboardingCardViewItem;", "", "Landroid/graphics/drawable/Drawable;", "itemBackgrounds", "Ljava/util/List;", "imageOrder", "Ljava/lang/String;", "", "swiped", "Z", "swipeStartPosition", "I", "getCurrentPosition", "currentPosition", "Companion", "SmoothLinearLayoutManager", "OnboardingItemAdapter", "OnboardingItemViewHolder", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderOnboarding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderOnboarding.kt\ncom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,589:1\n1#2:590\n1878#3,3:591\n1878#3,3:594\n*S KotlinDebug\n*F\n+ 1 TemplateViewHolderOnboarding.kt\ncom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding\n*L\n178#1:591,3\n212#1:594,3\n*E\n"})
public final class TemplateViewHolderOnboarding extends ViewHolder<OnboardingCardViewItem> {
    public static final float BOTH_MARGINS = 32.0f;
    public static final long COMPLETED_DURATION = 1000;

    @NotNull
    public static final String IMAGE_ORDER_FORMAT = "%d:%d";
    public static final float MARGIN = 16.0f;
    public static final int OPTED_IN = -1;
    public static final int SWIPE_POS_UNDEFINED = -1;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final OnboardingItemAdapter adapter;

    @NotNull
    private String imageOrder;

    @NotNull
    private final List<Drawable> itemBackgrounds;
    private OnboardingCardViewItem onboardingCardViewItem;

    @NotNull
    private final LinearLayout paginator;

    @NotNull
    private final RecyclerView rclrItems;

    @NotNull
    private final v snapper;
    private int swipeStartPosition;
    private boolean swiped;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ#\u0010\u0016\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001a\u001a\u00020\t2\n\u0010\u0018\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$OnboardingItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$OnboardingItemViewHolder;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding;", "<init>", "(Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding;)V", "", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "list", "", "submitList", "(Ljava/util/List;)V", "", "getRealItemCount", "()I", "realPosition", "getRealItem", "(I)Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "getItemCount", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$OnboardingItemViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$OnboardingItemViewHolder;I)V", "Ljava/util/List;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class OnboardingItemAdapter extends RecyclerView.h<OnboardingItemViewHolder> {

        @NotNull
        private List<OnboardingItem> list = CollectionsKt.emptyList();

        public OnboardingItemAdapter() {
        }

        public int getItemCount() {
            return getRealItemCount();
        }

        @Nullable
        public final OnboardingItem getRealItem(int realPosition) {
            if (this.list.isEmpty() || realPosition >= getRealItemCount()) {
                return null;
            }
            return this.list.get(realPosition);
        }

        public final int getRealItemCount() {
            return this.list.size();
        }

        public final void submitList(@NotNull List<OnboardingItem> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
            notifyDataSetChanged();
        }

        public void onBindViewHolder(@NotNull OnboardingItemViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind(this.list.get(position), position);
        }

        @NotNull
        public OnboardingItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            TemplateViewHolderOnboarding templateViewHolderOnboarding = TemplateViewHolderOnboarding.this;
            View viewInflate = layoutInflaterFrom.inflate(i.onboarding_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new OnboardingItemViewHolder(templateViewHolderOnboarding, viewInflate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0013¢\u0006\u0004\b)\u0010(R\u0016\u0010*\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u00106\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u001f\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00101R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010:R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$OnboardingItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding;Landroid/view/View;)V", "Lcom/disney/wdpro/support/views/HyperionButton;", "button", "", "setNotComplete", "(Lcom/disney/wdpro/support/views/HyperionButton;)V", "setComplete", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "item", "setNotOptedIn", "(Lcom/disney/wdpro/support/views/HyperionButton;Lcom/disney/wdpro/support/dashboard/OnboardingItem;)V", "setOptedIn", "setPrimaryCtaStyle", "(Lcom/disney/wdpro/support/dashboard/OnboardingItem;)V", "", "position", "updateView", "(I)V", "", "linkType", "", "ctaAnalytics", "buildAnalyticMap", "(Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/Action;", "action", Constants.CANCEL, "(Lcom/disney/wdpro/support/dashboard/Action;)V", "text", CBSpecialEventsConstants.ICON, "", "appendPeptasiaIcon", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/CharSequence;", "pos", "autoSwipe", "(Lcom/disney/wdpro/support/dashboard/OnboardingItem;I)V", "bind", "onboardingItem", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "card_item", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", CBSpecialEventsConstants.TITLE, "Landroid/widget/TextView;", "description", "primaryCta", "Lcom/disney/wdpro/support/views/HyperionButton;", "Landroid/widget/FrameLayout;", "cancelHit", "Landroid/widget/FrameLayout;", "scrollbarPadding", "Lcom/disney/wdpro/support/dashboard/module/onboarding/CustomTypefaceSpan;", "typefaceSpan", "Lcom/disney/wdpro/support/dashboard/module/onboarding/CustomTypefaceSpan;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class OnboardingItemViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ImageView cancel;

        @NotNull
        private final FrameLayout cancelHit;

        @NotNull
        private final ConstraintLayout card_item;

        @NotNull
        private final TextView description;

        @NotNull
        private final ImageView image;
        private OnboardingItem onboardingItem;

        @NotNull
        private final HyperionButton primaryCta;

        @NotNull
        private final FrameLayout scrollbarPadding;
        final /* synthetic */ TemplateViewHolderOnboarding this$0;

        @NotNull
        private final TextView title;

        @NotNull
        private final CustomTypefaceSpan typefaceSpan;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnboardingItemViewHolder(@NotNull TemplateViewHolderOnboarding templateViewHolderOnboarding, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderOnboarding;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(g.card_item);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.card_item = constraintLayoutFindViewById;
            View viewFindViewById = view.findViewById(g.opt_in_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ImageView imageView = (ImageView) viewFindViewById;
            this.image = imageView;
            View viewFindViewById2 = view.findViewById(g.title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.title = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(g.description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.description = (TextView) viewFindViewById3;
            Object objFindViewById = view.findViewById(g.primaryCta);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.primaryCta = (HyperionButton) objFindViewById;
            View viewFindViewById4 = view.findViewById(g.cancel);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.cancel = (ImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(g.cancel_hit);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.cancelHit = (FrameLayout) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(g.scrollbar_padding);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.scrollbarPadding = (FrameLayout) viewFindViewById6;
            this.typefaceSpan = new CustomTypefaceSpan(Typeface.create(h.h(view.getContext(), f.peptasia), 0));
            imageView.setClipToOutline(true);
        }

        private final CharSequence appendPeptasiaIcon(String text, String icon) {
            Integer intOrNull;
            String strValueOf = (icon == null || (intOrNull = StringsKt.toIntOrNull(icon, 16)) == null) ? null : String.valueOf((char) intOrNull.intValue());
            if (strValueOf == null) {
                return text;
            }
            SpannableString spannableString = new SpannableString(text + strValueOf);
            spannableString.setSpan(this.typefaceSpan, text.length(), text.length() + 1, 33);
            return spannableString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void autoSwipe(OnboardingItem item, int pos) {
            OnboardingCardViewItem onboardingCardViewItem = this.this$0.onboardingCardViewItem;
            OnboardingCardViewItem onboardingCardViewItem2 = null;
            if (onboardingCardViewItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                onboardingCardViewItem = null;
            }
            onboardingCardViewItem.setActionDone(false);
            int iFindFirstItemNotOptedIn = this.this$0.findFirstItemNotOptedIn(pos, -1);
            if (iFindFirstItemNotOptedIn == -1) {
                cancel(item.getCloseCta().getAction());
                return;
            }
            if (iFindFirstItemNotOptedIn != pos) {
                this.this$0.rclrItems.smoothScrollToPosition(iFindFirstItemNotOptedIn);
                TemplateViewHolderOnboarding templateViewHolderOnboarding = this.this$0;
                OnboardingCardViewItem onboardingCardViewItem3 = templateViewHolderOnboarding.onboardingCardViewItem;
                if (onboardingCardViewItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                } else {
                    onboardingCardViewItem2 = onboardingCardViewItem3;
                }
                templateViewHolderOnboarding.setSelectedItemId(onboardingCardViewItem2, iFindFirstItemNotOptedIn);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(OnboardingItemViewHolder onboardingItemViewHolder, CTA cta, View view) {
            onboardingItemViewHolder.cancel(cta.getAction());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, String> buildAnalyticMap(String linkType, Map<String, String> ctaAnalytics) {
            Map<String, String> mapBuildAnalyticMap = this.this$0.buildAnalyticMap(ctaAnalytics);
            mapBuildAnalyticMap.put("link.type", linkType);
            return mapBuildAnalyticMap;
        }

        private final void cancel(Action action) {
            x.n(((RecyclerView.g0) this).itemView.getContext(), ModelsKt.PREF_ONBOARDING_CLOSED, true);
            ActionHandler actionHandler = this.this$0.actionHandler;
            OnboardingItem onboardingItem = this.onboardingItem;
            if (onboardingItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onboardingItem");
                onboardingItem = null;
            }
            actionHandler.handleAction(action, buildAnalyticMap("SecondaryButton:Dismiss", onboardingItem.getCloseCta().getAnalytics()));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void setComplete(HyperionButton button) {
            button.setBackgroundResource(e.onboarding_cta_bg_selector_complete);
            button.setTextColor(androidx.core.content.a.getColorStateList(button.getContext(), c.onboarding_cta_color_selector_complete));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void setNotComplete(HyperionButton button) {
            button.setBackgroundResource(e.onboarding_cta_bg_selector_not_complete);
            button.setTextColor(androidx.core.content.a.getColorStateList(button.getContext(), c.onboarding_cta_color_selector_not_complete));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void setNotOptedIn(HyperionButton button, OnboardingItem item) {
            button.setEnabled(true);
            button.getBackground().setColorFilter(null);
            button.setText(item.getPrimaryCta().getText().getText());
            button.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            button.setContentDescription(item.getPrimaryCta().getText().getAccessibilityText());
            setNotComplete(button);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void setOptedIn(HyperionButton button, OnboardingItem item) {
            button.setEnabled(false);
            button.setText(item.getPrimaryCtaCompleted().getText().getText());
            button.setCompoundDrawablesWithIntrinsicBounds(e.ic_checkmark, 0, 0, 0);
            button.setCompoundDrawablePadding(e0.d(10.0f, this.primaryCta.getContext()));
            button.setContentDescription(item.getPrimaryCtaCompleted().getText().getAccessibilityText());
            setComplete(button);
        }

        private final void setPrimaryCtaStyle(OnboardingItem item) {
            HyperionButton hyperionButton = this.primaryCta;
            if (item.getOptedIn()) {
                setOptedIn(hyperionButton, item);
            } else {
                setNotOptedIn(hyperionButton, item);
            }
        }

        /* JADX WARN: Code duplicated, block: B:14:0x004f  */
        private final void updateView(int position) {
            ((RecyclerView.g0) this).itemView.setBackground((Drawable) this.this$0.itemBackgrounds.get(position));
            OnboardingCardViewItem onboardingCardViewItem = this.this$0.onboardingCardViewItem;
            OnboardingCardViewItem onboardingCardViewItem2 = null;
            if (onboardingCardViewItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                onboardingCardViewItem = null;
            }
            List<OnboardingItem> items = onboardingCardViewItem.getCardItem().getItems();
            if (position != items.size() - 1) {
                this.cancel.setVisibility(4);
            } else {
                OnboardingCardViewItem onboardingCardViewItem3 = this.this$0.onboardingCardViewItem;
                if (onboardingCardViewItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                } else {
                    onboardingCardViewItem2 = onboardingCardViewItem3;
                }
                if (onboardingCardViewItem2.getCardItem().getCloseButtonOnLastCard()) {
                    this.cancel.setVisibility(0);
                } else {
                    this.cancel.setVisibility(4);
                }
            }
            if (items.size() == 1) {
                this.scrollbarPadding.setVisibility(8);
            } else {
                this.scrollbarPadding.setVisibility(4);
            }
        }

        public final void bind(@NotNull final OnboardingItem item, final int pos) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.onboardingItem = item;
            updateView(pos);
            final CTA closeCta = item.getCloseCta();
            this.cancel.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dashboard.module.onboarding.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TemplateViewHolderOnboarding.OnboardingItemViewHolder.bind$lambda$0$0(this.a, closeCta, view);
                }
            });
            String imageRef = item.getImageDefinition().getImageRef();
            if (imageRef != null) {
                Context context = this.image.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                r.k(context, imageRef, this.image, Integer.valueOf(e.card_placeholder), null, false, null, 112, null);
            }
            Text title = item.getTitle();
            this.title.setText(title.getText());
            this.title.setContentDescription(title.getAccessibilityText());
            final CTA subtitle = item.getSubtitle();
            final TemplateViewHolderOnboarding templateViewHolderOnboarding = this.this$0;
            this.description.setText(appendPeptasiaIcon(subtitle.getText().getText(), subtitle.getIcon()));
            this.description.setContentDescription(subtitle.getText().getAccessibilityText());
            if (subtitle.getIcon() != null) {
                this.description.setOnClickListener(new n() { // from class: com.disney.wdpro.support.dashboard.module.onboarding.TemplateViewHolderOnboarding$OnboardingItemViewHolder$bind$4$1$1
                    @Override // com.disney.wdpro.support.views.n
                    public void onDebouncedClick(View v) {
                        templateViewHolderOnboarding.actionHandler.handleAction(subtitle.getAction(), this.buildAnalyticMap("AdditionalCTA:MoreInformation", subtitle.getAnalytics()));
                    }
                });
            }
            final CTA primaryCta = item.getPrimaryCta();
            final TemplateViewHolderOnboarding templateViewHolderOnboarding2 = this.this$0;
            OnboardingCardViewItem onboardingCardViewItem = templateViewHolderOnboarding2.onboardingCardViewItem;
            if (onboardingCardViewItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                onboardingCardViewItem = null;
            }
            onboardingCardViewItem.isActionDone();
            onboardingCardViewItem.getSelectedItemId();
            if (item.getOptedIn() && Intrinsics.areEqual(onboardingCardViewItem.getSelectedItemId(), templateViewHolderOnboarding2.findItemId(pos)) && onboardingCardViewItem.isActionDone()) {
                if (onboardingCardViewItem.isActionDone()) {
                    AppCompatButton appCompatButton = this.primaryCta;
                    if (appCompatButton != null) {
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(((RecyclerView.g0) this).itemView.getContext(), R.anim.fade_in);
                        animationLoadAnimation.setDuration(1000L);
                        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.dashboard.module.onboarding.TemplateViewHolderOnboarding$OnboardingItemViewHolder$bind$5$1$1$1
                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationEnd(Animation animation) {
                                this.this$0.autoSwipe(item, pos);
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationRepeat(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationStart(Animation animation) {
                            }
                        });
                        appCompatButton.startAnimation(animationLoadAnimation);
                    }
                } else {
                    autoSwipe(item, pos);
                }
            }
            setPrimaryCtaStyle(item);
            this.primaryCta.setOnClickListener(new n() { // from class: com.disney.wdpro.support.dashboard.module.onboarding.TemplateViewHolderOnboarding$OnboardingItemViewHolder$bind$5$2
                @Override // com.disney.wdpro.support.views.n
                public void onDebouncedClick(View v) {
                    OnboardingCardViewItem onboardingCardViewItem2 = templateViewHolderOnboarding2.onboardingCardViewItem;
                    if (onboardingCardViewItem2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                        onboardingCardViewItem2 = null;
                    }
                    onboardingCardViewItem2.setActionDone(false);
                    templateViewHolderOnboarding2.actionHandler.handleAction(primaryCta.getAction(), this.buildAnalyticMap("PrimaryButton:" + item.getPrimaryCta().getText().getText(), primaryCta.getAnalytics()));
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderOnboarding(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        RecyclerView recyclerViewFindViewById = view.findViewById(g.wizard_items);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.rclrItems = recyclerView;
        View viewFindViewById = view.findViewById(g.paginator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.paginator = (LinearLayout) viewFindViewById;
        this.itemBackgrounds = new ArrayList();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(IMAGE_ORDER_FORMAT, Arrays.copyOf(new Object[]{0, 0}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.imageOrder = str;
        this.swipeStartPosition = -1;
        v vVar = new v();
        vVar.attachToRecyclerView(recyclerView);
        this.snapper = vVar;
        OnboardingItemAdapter onboardingItemAdapter = new OnboardingItemAdapter();
        this.adapter = onboardingItemAdapter;
        recyclerView.setAdapter(onboardingItemAdapter);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setLayoutManager(new SmoothLinearLayoutManager(context, 0, false));
        recyclerView.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.support.dashboard.module.onboarding.TemplateViewHolderOnboarding.2
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                Map<String, String> swipeAnalytics;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (newState != 0) {
                    if (newState == 1 && TemplateViewHolderOnboarding.this.getCurrentPosition() != -1) {
                        TemplateViewHolderOnboarding templateViewHolderOnboarding = TemplateViewHolderOnboarding.this;
                        templateViewHolderOnboarding.swipeStartPosition = templateViewHolderOnboarding.getCurrentPosition();
                        TemplateViewHolderOnboarding.this.swiped = true;
                        return;
                    }
                    return;
                }
                OnboardingCardViewItem onboardingCardViewItem = TemplateViewHolderOnboarding.this.onboardingCardViewItem;
                if (onboardingCardViewItem == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
                    onboardingCardViewItem = null;
                }
                TemplateViewHolderOnboarding templateViewHolderOnboarding2 = TemplateViewHolderOnboarding.this;
                if (templateViewHolderOnboarding2.getCurrentPosition() != -1) {
                    templateViewHolderOnboarding2.setSelectedItemId(onboardingCardViewItem, templateViewHolderOnboarding2.getCurrentPosition());
                    templateViewHolderOnboarding2.onItemSelected(templateViewHolderOnboarding2.getCurrentPosition(), onboardingCardViewItem.getCardItem().getItems().size());
                    if (!templateViewHolderOnboarding2.swiped || templateViewHolderOnboarding2.swipeStartPosition == -1 || templateViewHolderOnboarding2.swipeStartPosition == templateViewHolderOnboarding2.getCurrentPosition()) {
                        return;
                    }
                    templateViewHolderOnboarding2.swiped = false;
                    templateViewHolderOnboarding2.swipeStartPosition = -1;
                    OnboardingItem realItem = templateViewHolderOnboarding2.adapter.getRealItem(templateViewHolderOnboarding2.getCurrentPosition());
                    if (realItem == null || (swipeAnalytics = realItem.getSwipeAnalytics()) == null) {
                        return;
                    }
                    templateViewHolderOnboarding2.actionHandler.handleAction(new Action.AnalyticsAction(false, 1, null), templateViewHolderOnboarding2.buildAnalyticMap(swipeAnalytics));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> buildAnalyticMap(Map<String, String> ctaAnalytics) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (ctaAnalytics != null) {
            linkedHashMap.putAll(ctaAnalytics);
        }
        linkedHashMap.put("imageorder", this.imageOrder);
        return linkedHashMap;
    }

    private final ImageView buildScrollbarSegment(Context context, int res, int count) {
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(res);
        imageView.setAdjustViewBounds(true);
        imageView.setLayoutParams(new LinearLayoutCompat.a((Resources.getSystem().getDisplayMetrics().widthPixels - e0.d(32.0f, context)) / count, e0.d(3.0f, context)));
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int findFirstItemNotOptedIn(int startPos, int skipPos) {
        OnboardingCardViewItem onboardingCardViewItem = this.onboardingCardViewItem;
        if (onboardingCardViewItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
            onboardingCardViewItem = null;
        }
        List<OnboardingItem> items = onboardingCardViewItem.getCardItem().getItems();
        int size = startPos;
        do {
            if (!items.get(size).getOptedIn() && size != skipPos) {
                return size;
            }
            size = (size + 1) % items.size();
        } while (size != startPos);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String findItemId(int index) {
        OnboardingCardViewItem onboardingCardViewItem = this.onboardingCardViewItem;
        if (onboardingCardViewItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
            onboardingCardViewItem = null;
        }
        return onboardingCardViewItem.getCardItem().getItems().get(index).getId();
    }

    private final int findItemIndex(String itemId) {
        OnboardingCardViewItem onboardingCardViewItem = this.onboardingCardViewItem;
        if (onboardingCardViewItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
            onboardingCardViewItem = null;
        }
        int i = 0;
        for (Object obj : onboardingCardViewItem.getCardItem().getItems()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((OnboardingItem) obj).getId(), itemId)) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    private final int getCurrentPos() {
        View viewFindSnapView;
        RecyclerView.q layoutManager = this.rclrItems.getLayoutManager();
        if (layoutManager == null || (viewFindSnapView = this.snapper.findSnapView(layoutManager)) == null) {
            return 0;
        }
        return this.rclrItems.getChildViewHolder(viewFindSnapView).getAdapterPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCurrentPosition() {
        return getCurrentPos();
    }

    private final void loadGradients(List<OnboardingItem> items) {
        this.itemBackgrounds.clear();
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OnboardingItem onboardingItem = (OnboardingItem) obj;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor(onboardingItem.getStartGradientColor()), Color.parseColor(onboardingItem.getEndGradientColor())});
            gradientDrawable.setCornerRadius(0.0f);
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            this.itemBackgrounds.add(i, gradientDrawable);
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lockHeightToTallestPage() {
        int realItemCount = this.adapter.getRealItemCount();
        if (realItemCount == 0 || this.rclrItems.getWidth() == 0) {
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.rclrItems.getWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.rclrItems.getContext());
        int iMax = 0;
        for (int i = 0; i < realItemCount; i++) {
            View viewInflate = layoutInflaterFrom.inflate(i.onboarding_item, (ViewGroup) this.rclrItems, false);
            OnboardingItem realItem = this.adapter.getRealItem(i);
            if (realItem != null) {
                TextView textView = (TextView) viewInflate.findViewById(g.title);
                if (textView != null) {
                    textView.setText(realItem.getTitle().getText());
                }
                TextView textView2 = (TextView) viewInflate.findViewById(g.description);
                if (textView2 != null) {
                    textView2.setText(realItem.getSubtitle().getText().getText());
                }
                viewInflate.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = Math.max(iMax, viewInflate.getMeasuredHeight());
            }
        }
        if (iMax <= 0 || this.rclrItems.getLayoutParams().height == iMax) {
            return;
        }
        RecyclerView recyclerView = this.rclrItems;
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        layoutParams.height = iMax;
        recyclerView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSelectedItemId(OnboardingCardViewItem cardViewItem, int position) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Integer numValueOf = Integer.valueOf(position + 1);
        OnboardingCardViewItem onboardingCardViewItem = this.onboardingCardViewItem;
        if (onboardingCardViewItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
            onboardingCardViewItem = null;
        }
        String str = String.format(IMAGE_ORDER_FORMAT, Arrays.copyOf(new Object[]{numValueOf, Integer.valueOf(onboardingCardViewItem.getCardItem().getItems().size())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.imageOrder = str;
        cardViewItem.setSelectedItemId(findItemId(position));
    }

    private final void syncPaginator(int currentPos) {
        this.paginator.removeAllViews();
        OnboardingCardViewItem onboardingCardViewItem = this.onboardingCardViewItem;
        if (onboardingCardViewItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onboardingCardViewItem");
            onboardingCardViewItem = null;
        }
        List<OnboardingItem> items = onboardingCardViewItem.getCardItem().getItems();
        if (items.size() == 1) {
            this.paginator.setVisibility(8);
            ((RecyclerView.g0) this).itemView.invalidate();
            return;
        }
        this.paginator.setVisibility(0);
        int size = items.size();
        for (int i = 0; i < size; i++) {
            int i2 = e.onboarding_scrollbar_off;
            if (i == currentPos) {
                i2 = e.onboarding_scrollbar_on;
            }
            LinearLayout linearLayout = this.paginator;
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            linearLayout.addView(buildScrollbarSegment(context, i2, items.size()));
        }
    }

    public final void onItemSelected(int position, int itemCount) {
        syncPaginator(position);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$SmoothLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "orientation", "", "reverseLayout", "(Landroid/content/Context;IZ)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "position", "", "smoothScrollToPosition", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;I)V", "", "millisecondsPreInch", "F", "SmoothScroller", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SmoothLinearLayoutManager extends LinearLayoutManager {
        public static final int $stable = 8;
        private final float millisecondsPreInch;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$SmoothLinearLayoutManager$SmoothScroller;", "Landroidx/recyclerview/widget/p;", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/support/dashboard/module/onboarding/TemplateViewHolderOnboarding$SmoothLinearLayoutManager;Landroid/content/Context;)V", "", "targetPosition", "Landroid/graphics/PointF;", "computeScrollVectorForPosition", "(I)Landroid/graphics/PointF;", "Landroid/util/DisplayMetrics;", "displayMetrics", "", "calculateSpeedPerPixel", "(Landroid/util/DisplayMetrics;)F", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private final class SmoothScroller extends p {
            final /* synthetic */ SmoothLinearLayoutManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SmoothScroller(@NotNull SmoothLinearLayoutManager smoothLinearLayoutManager, Context context) {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.this$0 = smoothLinearLayoutManager;
            }

            protected float calculateSpeedPerPixel(@NotNull DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return this.this$0.millisecondsPreInch / displayMetrics.densityDpi;
            }

            @Nullable
            public PointF computeScrollVectorForPosition(int targetPosition) {
                return this.this$0.computeScrollVectorForPosition(targetPosition);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmoothLinearLayoutManager(@NotNull Context context) {
            super(context, 1, false);
            Intrinsics.checkNotNullParameter(context, "context");
            this.millisecondsPreInch = 50.0f;
        }

        public void smoothScrollToPosition(@NotNull RecyclerView recyclerView, @Nullable RecyclerView.c0 state, int position) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SmoothScroller smoothScroller = new SmoothScroller(this, context);
            smoothScroller.setTargetPosition(position);
            startSmoothScroll(smoothScroller);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmoothLinearLayoutManager(@NotNull Context context, int i, boolean z) {
            super(context, i, z);
            Intrinsics.checkNotNullParameter(context, "context");
            this.millisecondsPreInch = 50.0f;
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull OnboardingCardViewItem cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        this.onboardingCardViewItem = cardViewItem;
        loadGradients(cardViewItem.getCardItem().getItems());
        int size = cardViewItem.getCardItem().getItems().size();
        this.adapter.submitList(cardViewItem.getCardItem().getItems());
        if (cardViewItem.getSelectedItemId().length() == 0) {
            int iFindFirstItemNotOptedIn = findFirstItemNotOptedIn(0, -1);
            if (iFindFirstItemNotOptedIn != -1) {
                setSelectedItemId(cardViewItem, iFindFirstItemNotOptedIn);
            } else {
                setSelectedItemId(cardViewItem, cardViewItem.getCardItem().getItems().size() - 1);
            }
        }
        int iFindItemIndex = findItemIndex(cardViewItem.getSelectedItemId());
        this.rclrItems.scrollToPosition(iFindItemIndex);
        onItemSelected(iFindItemIndex, size);
        this.rclrItems.post(new Runnable() { // from class: com.disney.wdpro.support.dashboard.module.onboarding.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lockHeightToTallestPage();
            }
        });
    }
}
