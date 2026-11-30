package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.model.CheckBoxExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiGuestPoliciesRecyclerItemBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0016B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ActionsListener;", "getActionsListener", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestPoliciesDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, GuestPoliciesRecyclerModel> {
    public static final int VIEW_TYPE = 105;

    @NotNull
    private final ActionsListener actionsListener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ActionsListener;", "", "onGuestPoliciesCheckChanged", "", "checked", "", "onViewGuestPolicies", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onGuestPoliciesCheckChanged(boolean checked);

        void onViewGuestPolicies();
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiGuestPoliciesRecyclerItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA;Landroid/view/ViewGroup;)V", "guestPoliciesCheckBox", "Landroid/widget/CheckBox;", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesRecyclerModel;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGuestPoliciesDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestPoliciesDA.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,93:1\n20#2:94\n*S KotlinDebug\n*F\n+ 1 GuestPoliciesDA.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ViewHolder\n*L\n37#1:94\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiGuestPoliciesRecyclerItemBinding> {

        @NotNull
        private final CheckBox guestPoliciesCheckBox;
        final /* synthetic */ GuestPoliciesDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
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
        public ViewHolder(@NotNull final GuestPoliciesDA guestPoliciesDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = guestPoliciesDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiGuestPoliciesRecyclerItemBinding dineUiGuestPoliciesRecyclerItemBindingInflate = DineUiGuestPoliciesRecyclerItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiGuestPoliciesRecyclerItemBindingInflate, "create(...)");
            super(dineUiGuestPoliciesRecyclerItemBindingInflate);
            CheckBox checkBox = getBinding().cbBookingGuestPolicies;
            Intrinsics.checkNotNullExpressionValue(checkBox, "cbBookingGuestPolicies");
            this.guestPoliciesCheckBox = checkBox;
            Context context = getBinding().getRoot().getContext();
            String string = context.getString(R.string.dine_booking_guest_policies);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, "Guest Policies", 0, false, 6, (Object) null);
            int length = string.length();
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesDA$ViewHolder$spannable$1$1
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    guestPoliciesDA.getActionsListener().onViewGuestPolicies();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                }
            }, iIndexOf$default, length, 33);
            CheckBoxExtensionsKt.applyDisneyStyle(checkBox);
            AppCompatTextView appCompatTextView = getBinding().tvBookingGuestPoliciesLink;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "tvBookingGuestPoliciesLink");
            if (appCompatTextView.getLinksClickable()) {
                appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
                appCompatTextView.setHighlightColor(context.getResources().getColor(android.R.color.transparent));
            }
            appCompatTextView.setText(spannableString);
            checkBox.setFocusable(true);
            if (com.disney.wdpro.support.util.b.r(context).u()) {
                appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GuestPoliciesDA.ViewHolder._init_$lambda$1(guestPoliciesDA, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(GuestPoliciesDA guestPoliciesDA, View view) {
            guestPoliciesDA.getActionsListener().onViewGuestPolicies();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(GuestPoliciesRecyclerModel guestPoliciesRecyclerModel, GuestPoliciesDA guestPoliciesDA, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
            guestPoliciesRecyclerModel.setChecked(z);
            guestPoliciesDA.getActionsListener().onGuestPoliciesCheckChanged(z);
        }

        public final void bind$dine_ui_release(@NotNull final GuestPoliciesRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.guestPoliciesCheckBox.setChecked(item.getIsChecked());
            CheckBox checkBox = this.guestPoliciesCheckBox;
            final GuestPoliciesDA guestPoliciesDA = this.this$0;
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.a
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    GuestPoliciesDA.ViewHolder.bind$lambda$0(item, guestPoliciesDA, compoundButton, z);
                }
            });
        }
    }

    @Inject
    public GuestPoliciesDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    @NotNull
    public final ActionsListener getActionsListener() {
        return this.actionsListener;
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
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull GuestPoliciesRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
