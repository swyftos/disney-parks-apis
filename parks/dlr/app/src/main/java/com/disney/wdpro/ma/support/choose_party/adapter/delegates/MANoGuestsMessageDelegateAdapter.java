package com.disney.wdpro.ma.support.choose_party.adapter.delegates;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.choose_party.R;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MATextStyleConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MATextStyleConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.custom_view.MASimpleMessageView;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$ViewHolder;", "holder", "item", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$Model;)V", "Companion", "ViewHolder", "Model", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MANoGuestsMessageDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_no_guests_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$Companion;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "VIEW_TYPE", OppStringUtils.EMPTY_STRING, "getVIEW_TYPE", "()I", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MANoGuestsMessageDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter;Landroid/view/View;)V", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/ma/support/list_ui/adapter/custom_view/MASimpleMessageView;", "messageViews", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "messageViewTexts", OppStringUtils.EMPTY_STRING, "removeExtraViews", "(Ljava/util/List;Ljava/util/List;)V", "messageViewText", OppStringUtils.EMPTY_STRING, "addPadding", OppStringUtils.EMPTY_STRING, "marginBetweenMessages", "addMessageView", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;ZI)V", "messageView", "setupView", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/custom_view/MASimpleMessageView;Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;ZI)V", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$Model;", "item", "bind", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$Model;)V", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMANoGuestsMessageDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MANoGuestsMessageDelegateAdapter.kt\ncom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$ViewHolder\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n477#2:113\n1878#3,3:114\n1869#3,2:117\n*S KotlinDebug\n*F\n+ 1 MANoGuestsMessageDelegateAdapter.kt\ncom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$ViewHolder\n*L\n39#1:113\n47#1:114,3\n65#1:117,2\n*E\n"})
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final LinearLayout container;
        final /* synthetic */ MANoGuestsMessageDelegateAdapter this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MANoGuestsMessageDelegateAdapter mANoGuestsMessageDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mANoGuestsMessageDelegateAdapter;
            View viewFindViewById = view.findViewById(R.id.ma_no_guests_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.container = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.ma_no_guests_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.titleTextView = (TextView) viewFindViewById2;
        }

        private final void addMessageView(MATextStyleConfig messageViewText, boolean addPadding, int marginBetweenMessages) {
            Context context = this.container.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View mASimpleMessageView = new MASimpleMessageView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
            setupView(mASimpleMessageView, messageViewText, addPadding, marginBetweenMessages);
            this.container.addView(mASimpleMessageView);
        }

        private final void removeExtraViews(List<MASimpleMessageView> messageViews, List<MATextStyleConfig> messageViewTexts) {
            if (messageViewTexts.size() < messageViews.size()) {
                Iterator<T> it = messageViews.subList(!messageViewTexts.isEmpty() ? messageViewTexts.size() - 1 : 0, messageViews.size()).iterator();
                while (it.hasNext()) {
                    this.container.removeView((MASimpleMessageView) it.next());
                }
            }
        }

        private final void setupView(MASimpleMessageView messageView, MATextStyleConfig messageViewText, boolean addPadding, int marginBetweenMessages) {
            messageView.setupView(new MASimpleMessageView.Config(messageViewText));
            if (addPadding) {
                int paddingLeft = messageView.getPaddingLeft();
                int paddingTop = messageView.getPaddingTop();
                int paddingRight = messageView.getPaddingRight();
                Context context = messageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                messageView.setPadding(paddingLeft, paddingTop, paddingRight, DpPxHelperExtensionsKt.getDimensionPixelSize(context, marginBetweenMessages));
                return;
            }
            int paddingLeft2 = messageView.getPaddingLeft();
            int paddingTop2 = messageView.getPaddingTop();
            int paddingRight2 = messageView.getPaddingRight();
            Context context2 = messageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            messageView.setPadding(paddingLeft2, paddingTop2, paddingRight2, DpPxHelperExtensionsKt.getDimensionPixelSize(context2, R.dimen.zero_dimen));
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Sequence sequenceFilter = SequencesKt.filter(x0.a(this.container), new Function1<Object, Boolean>() { // from class: com.disney.wdpro.ma.support.choose_party.adapter.delegates.MANoGuestsMessageDelegateAdapter$ViewHolder$bind$$inlined$filterIsInstance$1
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m5invoke(Object obj) {
                    return Boolean.valueOf(obj instanceof MASimpleMessageView);
                }
            });
            Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
            List<MASimpleMessageView> list = SequencesKt.toList(sequenceFilter);
            List<MATextStyleConfig> messageConfigs = item.getMessageConfigs();
            MATextStyleConfigKt.applyTextConfig(this.titleTextView, item.getTitleConfig());
            removeExtraViews(list, messageConfigs);
            int i = 0;
            for (Object obj : messageConfigs) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                MATextStyleConfig mATextStyleConfig = (MATextStyleConfig) obj;
                MASimpleMessageView mASimpleMessageView = (MASimpleMessageView) CollectionsKt.getOrNull(list, i);
                boolean z = i != CollectionsKt.getLastIndex(messageConfigs);
                int marginBetweenMessages = item.getMarginBetweenMessages();
                if (mASimpleMessageView != null) {
                    setupView(mASimpleMessageView, mATextStyleConfig, z, marginBetweenMessages);
                } else {
                    addMessageView(mATextStyleConfig, z, marginBetweenMessages);
                }
                i = i2;
            }
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_no_guests_message, false, 2, null));
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0001H\u0016J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0001H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "titleConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "messageConfigs", OppStringUtils.EMPTY_STRING, "marginBetweenMessages", OppStringUtils.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;Ljava/util/List;I)V", "getTitleConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "getMessageConfigs", "()Ljava/util/List;", "getMarginBetweenMessages", "()I", "compareContentTo", OppStringUtils.EMPTY_STRING, "other", "isTheSameAs", "getViewType", "component1", "component2", "component3", "copy", "equals", OppStringUtils.EMPTY_STRING, "hashCode", "toString", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        private final int marginBetweenMessages;

        @NotNull
        private final List<MATextStyleConfig> messageConfigs;

        @NotNull
        private final MATextStyleConfig titleConfig;

        public Model(@NotNull MATextStyleConfig mATextStyleConfig, @NotNull List<MATextStyleConfig> list, int i) {
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "titleConfig");
            Intrinsics.checkNotNullParameter(list, "messageConfigs");
            this.titleConfig = mATextStyleConfig;
            this.messageConfigs = list;
            this.marginBetweenMessages = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, MATextStyleConfig mATextStyleConfig, List list, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mATextStyleConfig = model.titleConfig;
            }
            if ((i2 & 2) != 0) {
                list = model.messageConfigs;
            }
            if ((i2 & 4) != 0) {
                i = model.marginBetweenMessages;
            }
            return model.copy(mATextStyleConfig, list, i);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MATextStyleConfig getTitleConfig() {
            return this.titleConfig;
        }

        @NotNull
        public final List<MATextStyleConfig> component2() {
            return this.messageConfigs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMarginBetweenMessages() {
            return this.marginBetweenMessages;
        }

        @NotNull
        public final Model copy(@NotNull MATextStyleConfig titleConfig, @NotNull List<MATextStyleConfig> messageConfigs, int marginBetweenMessages) {
            Intrinsics.checkNotNullParameter(titleConfig, "titleConfig");
            Intrinsics.checkNotNullParameter(messageConfigs, "messageConfigs");
            return new Model(titleConfig, messageConfigs, marginBetweenMessages);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.titleConfig, model.titleConfig) && Intrinsics.areEqual(this.messageConfigs, model.messageConfigs) && this.marginBetweenMessages == model.marginBetweenMessages;
        }

        public final int getMarginBetweenMessages() {
            return this.marginBetweenMessages;
        }

        @NotNull
        public final List<MATextStyleConfig> getMessageConfigs() {
            return this.messageConfigs;
        }

        @NotNull
        public final MATextStyleConfig getTitleConfig() {
            return this.titleConfig;
        }

        public int getViewType() {
            return MANoGuestsMessageDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return (((this.titleConfig.hashCode() * 31) + this.messageConfigs.hashCode()) * 31) + Integer.hashCode(this.marginBetweenMessages);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.titleConfig, ((Model) other).titleConfig);
        }

        @NotNull
        public String toString() {
            return "Model(titleConfig=" + this.titleConfig + ", messageConfigs=" + this.messageConfigs + ", marginBetweenMessages=" + this.marginBetweenMessages + ")";
        }

        public /* synthetic */ Model(MATextStyleConfig mATextStyleConfig, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(mATextStyleConfig, list, (i2 & 4) != 0 ? R.dimen.margin_large : i);
        }
    }
}
