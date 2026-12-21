package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.ChatIconBaymaxView;
import com.go.disney.disneycruise.common.view.ShipTimeClockView;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HeaderHomeSectionDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0016B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00060\u0002R\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$HeaderHomeSectionItem;", "Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$OnInteractionListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$OnInteractionListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$ViewHolder;Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$HeaderHomeSectionItem;)V", "Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$OnInteractionListener;", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$OnInteractionListener;", "HeaderHomeSectionItem", "ViewHolder", "OnInteractionListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HeaderHomeSectionDA implements DelegateAdapter<ViewHolder, HeaderHomeSectionItem> {
    private final OnInteractionListener listener;

    /* JADX INFO: compiled from: HeaderHomeSectionDA.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$OnInteractionListener;", "", "onShipTimeClicked", "", "onChatIconSelected", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface OnInteractionListener {
        void onChatIconSelected();

        void onShipTimeClicked();
    }

    public HeaderHomeSectionDA(OnInteractionListener onInteractionListener) {
        Intrinsics.checkNotNullParameter(onInteractionListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = onInteractionListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent != null ? parent.getContext() : null).inflate(R$layout.view_dashboard_home_header_section, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    public void onBindViewHolder(ViewHolder holder, HeaderHomeSectionItem item) {
        if (holder != null) {
            holder.bind(this.listener, item);
        }
    }

    /* JADX INFO: compiled from: HeaderHomeSectionDA.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010\u001e\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001a\u0010\u001a\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$HeaderHomeSectionItem;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "()V", "viewType", "", "chatMessageCount", "getChatMessageCount", "()I", "setChatMessageCount", "(I)V", "displayShipTime", "", "getDisplayShipTime", "()Z", "setDisplayShipTime", "(Z)V", "shipTime", "", "getShipTime", "()Ljava/lang/String;", "setShipTime", "(Ljava/lang/String;)V", "shipTimeErrorState", "getShipTimeErrorState", "setShipTimeErrorState", "isFirstElementFocusable", "setFirstElementFocusable", "setViewType", "", "getViewType", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static class HeaderHomeSectionItem implements RecyclerViewType {
        private int chatMessageCount;
        private boolean displayShipTime;
        private boolean isFirstElementFocusable;
        private String shipTime = "";
        private boolean shipTimeErrorState;
        private int viewType;

        public final int getChatMessageCount() {
            return this.chatMessageCount;
        }

        public final void setChatMessageCount(int i) {
            this.chatMessageCount = i;
        }

        public final boolean getDisplayShipTime() {
            return this.displayShipTime;
        }

        public final void setDisplayShipTime(boolean z) {
            this.displayShipTime = z;
        }

        public final String getShipTime() {
            return this.shipTime;
        }

        public final void setShipTime(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.shipTime = str;
        }

        public final boolean getShipTimeErrorState() {
            return this.shipTimeErrorState;
        }

        public final void setShipTimeErrorState(boolean z) {
            this.shipTimeErrorState = z;
        }

        /* JADX INFO: renamed from: isFirstElementFocusable, reason: from getter */
        public final boolean getIsFirstElementFocusable() {
            return this.isFirstElementFocusable;
        }

        public final void setFirstElementFocusable(boolean z) {
            this.isFirstElementFocusable = z;
        }

        public final void setViewType(int viewType) {
            this.viewType = viewType;
        }

        public int getViewType() {
            return this.viewType;
        }
    }

    /* JADX INFO: compiled from: HeaderHomeSectionDA.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0017\u001a\n \u0011*\u0004\u0018\u00010\u00160\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA;Landroid/view/View;)V", "Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$OnInteractionListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$HeaderHomeSectionItem;", "item", "", "bind", "(Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$OnInteractionListener;Lcom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$HeaderHomeSectionItem;)V", "viewToFocus", "setTextAccessibilityFocus", "(Landroid/view/View;)V", "Lcom/go/disney/disneycruise/common/view/ShipTimeClockView;", "kotlin.jvm.PlatformType", "shipTimeClockButton", "Lcom/go/disney/disneycruise/common/view/ShipTimeClockView;", "getShipTimeClockButton", "()Lcom/go/disney/disneycruise/common/view/ShipTimeClockView;", "Lcom/go/disney/disneycruise/common/view/ChatIconBaymaxView;", "linkYourReservationChatIcon", "Lcom/go/disney/disneycruise/common/view/ChatIconBaymaxView;", "getLinkYourReservationChatIcon", "()Lcom/go/disney/disneycruise/common/view/ChatIconBaymaxView;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nHeaderHomeSectionDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderHomeSectionDA.kt\ncom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$ViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,116:1\n255#2:117\n*S KotlinDebug\n*F\n+ 1 HeaderHomeSectionDA.kt\ncom/go/disney/disneycruise/common/adapter/HeaderHomeSectionDA$ViewHolder\n*L\n89#1:117\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final ChatIconBaymaxView linkYourReservationChatIcon;
        private final ShipTimeClockView shipTimeClockButton;
        final /* synthetic */ HeaderHomeSectionDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(HeaderHomeSectionDA headerHomeSectionDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = headerHomeSectionDA;
            this.shipTimeClockButton = (ShipTimeClockView) view.findViewById(R$id.shipTimeClockButton);
            this.linkYourReservationChatIcon = (ChatIconBaymaxView) view.findViewById(R$id.linkYourReservationChatIcon);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.go.disney.disneycruise.common.view.ShipTimeClockView] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void bind(final OnInteractionListener listener, HeaderHomeSectionItem item) {
            ConstraintLayout constraintLayout;
            Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            ?? r0 = this.shipTimeClockButton;
            if (item != null && item.getDisplayShipTime() && item.getShipTime().length() > 0) {
                r0.setVisibility(0);
                r0.setTimeString(item.getShipTime());
                r0.setErrorState(item.getShipTimeErrorState());
                r0.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.HeaderHomeSectionDA$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        listener.onShipTimeClicked();
                    }
                });
            } else {
                r0.setVisibility(8);
            }
            ChatIconBaymaxView chatIconBaymaxView = this.linkYourReservationChatIcon;
            if (item != null) {
                chatIconBaymaxView.setCounter(item.getChatMessageCount());
            }
            chatIconBaymaxView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.HeaderHomeSectionDA$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    listener.onChatIconSelected();
                }
            });
            if (item == null || !item.getIsFirstElementFocusable() || this.shipTimeClockButton.isAccessibilityFocused() || this.linkYourReservationChatIcon.isAccessibilityFocused()) {
                return;
            }
            ConstraintLayout constraintLayout2 = this.shipTimeClockButton;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "shipTimeClockButton");
            if (constraintLayout2.getVisibility() == 0) {
                constraintLayout = this.shipTimeClockButton;
            } else {
                constraintLayout = this.linkYourReservationChatIcon;
            }
            Intrinsics.checkNotNull(constraintLayout);
            setTextAccessibilityFocus(constraintLayout);
        }

        public final void setTextAccessibilityFocus(View viewToFocus) {
            Intrinsics.checkNotNullParameter(viewToFocus, "viewToFocus");
            AccessibilityUtils.INSTANCE.setAccessibilityFocus(viewToFocus, 500L, true);
        }
    }
}
