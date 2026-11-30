package com.disney.wdpro.dine.mvvm.modify.party.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiBinderDiningPartyParticipantBinding;
import com.disney.wdpro.dine.view.AnimateRecyclerViewHolder;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0013\u0014\u0015\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ActionListener;", "actionListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ActionListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;)V", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ActionListener;", "Companion", "ViewHolder", "Model", "ActionListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParticipantDA implements c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 701;

    @NotNull
    private final ActionListener actionListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ActionListener;", "", "onParticipantClicked", "", "model", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionListener {
        void onParticipantClicked(@NotNull Model model);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ViewHolder;", "Lcom/disney/wdpro/dine/view/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiBinderDiningPartyParticipantBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA;Landroid/view/ViewGroup;)V", "getParent", "()Landroid/view/ViewGroup;", "nameTextView", "Landroid/widget/TextView;", "checkBox", "Landroid/widget/ImageView;", "avatar", "bind", "", "model", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nParticipantDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParticipantDA.kt\ncom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ViewHolder\n+ 2 AnimateRecyclerViewHolder.kt\ncom/disney/wdpro/dine/view/AnimateRecyclerViewHolder$Companion\n*L\n1#1,77:1\n22#2:78\n*S KotlinDebug\n*F\n+ 1 ParticipantDA.kt\ncom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ViewHolder\n*L\n33#1:78\n*E\n"})
    public final class ViewHolder extends AnimateRecyclerViewHolder<DineUiBinderDiningPartyParticipantBinding> {

        @NotNull
        private final ImageView avatar;

        @NotNull
        private final ImageView checkBox;

        @NotNull
        private final TextView nameTextView;

        @NotNull
        private final ViewGroup parent;
        final /* synthetic */ ParticipantDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ParticipantDA participantDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = participantDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiBinderDiningPartyParticipantBinding dineUiBinderDiningPartyParticipantBindingInflate = DineUiBinderDiningPartyParticipantBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiBinderDiningPartyParticipantBindingInflate, "create(...)");
            super(dineUiBinderDiningPartyParticipantBindingInflate);
            this.parent = viewGroup;
            TextView textView = getBinding().name;
            Intrinsics.checkNotNullExpressionValue(textView, f0.NAME_PROPERTY);
            this.nameTextView = textView;
            ImageView imageView = getBinding().checkBox;
            Intrinsics.checkNotNullExpressionValue(imageView, "checkBox");
            this.checkBox = imageView;
            ImageView imageView2 = getBinding().avatar;
            Intrinsics.checkNotNullExpressionValue(imageView2, "avatar");
            this.avatar = imageView2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(ParticipantDA participantDA, Model model, View view) {
            participantDA.actionListener.onParticipantClicked(model);
        }

        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            ImageView imageView = this.checkBox;
            imageView.setBackgroundResource(!model.isEnabled() ? R.drawable.ic_dine_selector_checkbox_gray : R.drawable.ic_dine_selector_checkbox_green);
            imageView.setEnabled(model.isEnabled());
            imageView.setSelected(model.isChecked());
            this.nameTextView.setText(model.getName());
            ViewExtensionsKt.loadAvatarInto(this.avatar, model.getAvatarUrl());
            LinearLayout root = getBinding().getRoot();
            final ParticipantDA participantDA = this.this$0;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.modify.party.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ParticipantDA.ViewHolder.bind$lambda$1(participantDA, model, view);
                }
            });
        }

        @NotNull
        public final ViewGroup getParent() {
            return this.parent;
        }
    }

    @Inject
    public ParticipantDA(@NotNull ActionListener actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.actionListener = actionListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JD\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0010J\u0010\u0010\u001a\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000eJ\u001a\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u0010R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b\u0006\u0010\u0013\"\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b\u0007\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0016¨\u0006'"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", f0.NAME_PROPERTY, "avatarUrl", "", "isChecked", "isEnabled", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "guest", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLcom/disney/wdpro/service/model/itinerary/Guest;)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "()Lcom/disney/wdpro/service/model/itinerary/Guest;", "copy", "(Ljava/lang/String;Ljava/lang/String;ZZLcom/disney/wdpro/service/model/itinerary/Guest;)Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getAvatarUrl", "Z", "setChecked", "(Z)V", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "getGuest", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {

        @Nullable
        private final String avatarUrl;

        @NotNull
        private final Guest guest;
        private boolean isChecked;
        private final boolean isEnabled;

        @NotNull
        private final String name;

        public Model(@NotNull String str, @Nullable String str2, boolean z, boolean z2, @NotNull Guest guest) {
            Intrinsics.checkNotNullParameter(str, f0.NAME_PROPERTY);
            Intrinsics.checkNotNullParameter(guest, "guest");
            this.name = str;
            this.avatarUrl = str2;
            this.isChecked = z;
            this.isEnabled = z2;
            this.guest = guest;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, String str2, boolean z, boolean z2, Guest guest, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.name;
            }
            if ((i & 2) != 0) {
                str2 = model.avatarUrl;
            }
            if ((i & 4) != 0) {
                z = model.isChecked;
            }
            if ((i & 8) != 0) {
                z2 = model.isEnabled;
            }
            if ((i & 16) != 0) {
                guest = model.guest;
            }
            Guest guest2 = guest;
            boolean z3 = z;
            return model.copy(str, str2, z3, z2, guest2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAvatarUrl() {
            return this.avatarUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Guest getGuest() {
            return this.guest;
        }

        @NotNull
        public final Model copy(@NotNull String name, @Nullable String avatarUrl, boolean isChecked, boolean isEnabled, @NotNull Guest guest) {
            Intrinsics.checkNotNullParameter(name, f0.NAME_PROPERTY);
            Intrinsics.checkNotNullParameter(guest, "guest");
            return new Model(name, avatarUrl, isChecked, isEnabled, guest);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.name, model.name) && Intrinsics.areEqual(this.avatarUrl, model.avatarUrl) && this.isChecked == model.isChecked && this.isEnabled == model.isEnabled && Intrinsics.areEqual(this.guest, model.guest);
        }

        @Nullable
        public final String getAvatarUrl() {
            return this.avatarUrl;
        }

        @NotNull
        public final Guest getGuest() {
            return this.guest;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 701;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            String str = this.avatarUrl;
            return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isChecked)) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + this.guest.hashCode();
        }

        public final boolean isChecked() {
            return this.isChecked;
        }

        public final boolean isEnabled() {
            return this.isEnabled;
        }

        public final void setChecked(boolean z) {
            this.isChecked = z;
        }

        @NotNull
        public String toString() {
            return "Model(name=" + this.name + ", avatarUrl=" + this.avatarUrl + ", isChecked=" + this.isChecked + ", isEnabled=" + this.isEnabled + ", guest=" + this.guest + ")";
        }

        public /* synthetic */ Model(String str, String str2, boolean z, boolean z2, Guest guest, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, z, (i & 8) != 0 ? true : z2, guest);
        }
    }
}
