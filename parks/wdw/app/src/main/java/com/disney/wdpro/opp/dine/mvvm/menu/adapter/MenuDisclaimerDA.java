package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.databinding.OppDineMenuDisclaimerContainerBinding;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.squareup.picasso.Picasso;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u000f\u0010\u0011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$ViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$ViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$Model;)V", "Companion", "ViewHolder", "Model", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuDisclaimerDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 311;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0015\u001a\n \u0010*\u0004\u0018\u00010\u00140\u00142\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010 \u001a\n \u0010*\u0004\u0018\u00010\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuDisclaimerContainerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuDisclaimerContainerBinding;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "layoutId", "Lkotlin/Function1;", "Landroid/view/View;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "block", "loadDisclaimer", "(ILkotlin/jvm/functions/Function1;)Landroid/view/View;", "view", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "findTitleTextView", "(Landroid/view/View;)Landroid/widget/TextView;", "findDescriptionTextView", "Landroid/widget/ImageView;", "findIconImageView", "(Landroid/view/View;)Landroid/widget/ImageView;", "findPeptasiaIconView", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$Model;", "model", "bind", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$Model;)V", "Landroid/widget/FrameLayout;", "container", "Landroid/widget/FrameLayout;", "Landroid/text/method/MovementMethod;", "linkMovementMethod", "Landroid/text/method/MovementMethod;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final FrameLayout container;
        private final MovementMethod linkMovementMethod;
        final /* synthetic */ MenuDisclaimerDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MenuDisclaimerDA menuDisclaimerDA, OppDineMenuDisclaimerContainerBinding oppDineMenuDisclaimerContainerBinding) {
            super(oppDineMenuDisclaimerContainerBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineMenuDisclaimerContainerBinding, "binding");
            this.this$0 = menuDisclaimerDA;
            FrameLayout frameLayout = oppDineMenuDisclaimerContainerBinding.oppDineMenuDisclaimerContainer;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "oppDineMenuDisclaimerContainer");
            this.container = frameLayout;
            this.linkMovementMethod = LinkMovementMethod.getInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(ViewHolder viewHolder, Model model, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            TextView textViewFindTitleTextView = viewHolder.findTitleTextView(view);
            if (textViewFindTitleTextView != null) {
                textViewFindTitleTextView.setText(model.getTitle());
            }
            TextView textViewFindDescriptionTextView = viewHolder.findDescriptionTextView(view);
            if (textViewFindDescriptionTextView != null) {
                textViewFindDescriptionTextView.setText(model.getMessage());
            }
            ImageView imageViewFindIconImageView = viewHolder.findIconImageView(view);
            if (imageViewFindIconImageView != null) {
                String iconUrl = model.getIconUrl();
                if (iconUrl == null || iconUrl.length() == 0) {
                    ViewExtensionKt.setAsGone(imageViewFindIconImageView);
                } else {
                    Picasso.get().load(model.getIconUrl()).into(imageViewFindIconImageView);
                    ViewExtensionKt.setAsVisible(imageViewFindIconImageView);
                }
            }
            TextView textViewFindPeptasiaIconView = viewHolder.findPeptasiaIconView(view);
            if (textViewFindPeptasiaIconView != null) {
                String iconUrl2 = model.getIconUrl();
                if ((iconUrl2 == null || iconUrl2.length() == 0) && model.getIconTextStyle() != 1) {
                    textViewFindPeptasiaIconView.setTextAppearance(model.getIconTextStyle());
                    ViewExtensionKt.setAsVisible(textViewFindPeptasiaIconView);
                } else {
                    ViewExtensionKt.setAsGone(textViewFindPeptasiaIconView);
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$1(ViewHolder viewHolder, Model model, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            TextView textViewFindTitleTextView = viewHolder.findTitleTextView(view);
            if (textViewFindTitleTextView != null) {
                textViewFindTitleTextView.setText(model.getTitle());
            }
            TextView textViewFindDescriptionTextView = viewHolder.findDescriptionTextView(view);
            if (textViewFindDescriptionTextView != null) {
                textViewFindDescriptionTextView.setText(model.getSanitizedMessage());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$2(ViewHolder viewHolder, Model model, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            TextView textViewFindTitleTextView = viewHolder.findTitleTextView(view);
            if (textViewFindTitleTextView != null) {
                textViewFindTitleTextView.setText(model.getTitle());
            }
            TextView textViewFindDescriptionTextView = viewHolder.findDescriptionTextView(view);
            if (textViewFindDescriptionTextView != null) {
                textViewFindDescriptionTextView.setText(model.getMessage());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$3(ViewHolder viewHolder, Model model, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            TextView textViewFindDescriptionTextView = viewHolder.findDescriptionTextView(view);
            if (textViewFindDescriptionTextView != null) {
                textViewFindDescriptionTextView.setText(model.getMessage());
            }
            return Unit.INSTANCE;
        }

        private final TextView findDescriptionTextView(View view) {
            return (TextView) view.findViewById(R.id.opp_disclaimer_text);
        }

        private final ImageView findIconImageView(View view) {
            return (ImageView) view.findViewById(R.id.icon_image_view);
        }

        private final TextView findPeptasiaIconView(View view) {
            return (TextView) view.findViewById(R.id.icon_peptasia);
        }

        private final TextView findTitleTextView(View view) {
            return (TextView) view.findViewById(R.id.opp_disclaimer_title);
        }

        private final View loadDisclaimer(int layoutId, Function1<? super View, Unit> block) {
            View viewInflate = View.inflate(this.container.getContext(), layoutId, null);
            Intrinsics.checkNotNull(viewInflate);
            block.invoke(viewInflate);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
            return viewInflate;
        }

        public final void bind(@NotNull final Model model) {
            View viewLoadDisclaimer;
            Intrinsics.checkNotNullParameter(model, "model");
            if (model.hasAllAttributes()) {
                viewLoadDisclaimer = loadDisclaimer(R.layout.opp_dine_menu_disclaimer_with_icon, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.d
                    public final Object invoke(Object obj) {
                        return MenuDisclaimerDA.ViewHolder.bind$lambda$0(this.a, model, (View) obj);
                    }
                });
            } else if (model.hasTitleAndText()) {
                viewLoadDisclaimer = model.hasLinkOnContent() ? loadDisclaimer(R.layout.opp_dine_menu_disclaimer_with_links, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.e
                    public final Object invoke(Object obj) {
                        return MenuDisclaimerDA.ViewHolder.bind$lambda$1(this.a, model, (View) obj);
                    }
                }) : loadDisclaimer(R.layout.opp_dine_menu_disclaimer_with_title_and_text, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.f
                    public final Object invoke(Object obj) {
                        return MenuDisclaimerDA.ViewHolder.bind$lambda$2(this.a, model, (View) obj);
                    }
                });
            } else if (!model.hasOnlyText()) {
                return;
            } else {
                viewLoadDisclaimer = loadDisclaimer(R.layout.opp_dine_menu_disclaimer_just_text, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.g
                    public final Object invoke(Object obj) {
                        return MenuDisclaimerDA.ViewHolder.bind$lambda$3(this.a, model, (View) obj);
                    }
                });
            }
            FrameLayout frameLayout = this.container;
            frameLayout.removeAllViews();
            frameLayout.addView(viewLoadDisclaimer);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineMenuDisclaimerContainerBinding oppDineMenuDisclaimerContainerBindingInflate = OppDineMenuDisclaimerContainerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineMenuDisclaimerContainerBindingInflate, "inflate(...)");
        return new ViewHolder(this, oppDineMenuDisclaimerContainerBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B1\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0017J\r\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b \u0010\u000fJ>\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b#\u0010\u001cJ\u0010\u0010$\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b$\u0010\u000fJ\u001a\u0010'\u001a\u00020\u00152\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b+\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b,\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u000f¨\u00060"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/os/Parcelable;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", "message", "iconUrl", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "iconTextStyle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "getViewType", "()I", "flags", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hasAllAttributes", "()Z", "hasTitleAndText", "hasOnlyText", "hasLinkOnContent", "getSanitizedMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$Model;", "toString", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getMessage", "getIconUrl", "I", "getIconTextStyle", "CREATOR", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements com.disney.wdpro.commons.adapter.g, Parcelable {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final int iconTextStyle;

        @Nullable
        private final String iconUrl;

        @Nullable
        private final String message;

        @Nullable
        private final String title;

        /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuDisclaimerDA$Model$CREATOR, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$Model$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$Model;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "size", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(I)[Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$Model;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion implements Parcelable.Creator<Model> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public Model createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Model(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public Model[] newArray(int size) {
                return new Model[size];
            }
        }

        public Model(@Nullable String str, @Nullable String str2, @Nullable String str3, int i) {
            this.title = str;
            this.message = str2;
            this.iconUrl = str3;
            this.iconTextStyle = i;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, String str2, String str3, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = model.title;
            }
            if ((i2 & 2) != 0) {
                str2 = model.message;
            }
            if ((i2 & 4) != 0) {
                str3 = model.iconUrl;
            }
            if ((i2 & 8) != 0) {
                i = model.iconTextStyle;
            }
            return model.copy(str, str2, str3, i);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIconUrl() {
            return this.iconUrl;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getIconTextStyle() {
            return this.iconTextStyle;
        }

        @NotNull
        public final Model copy(@Nullable String title, @Nullable String message, @Nullable String iconUrl, int iconTextStyle) {
            return new Model(title, message, iconUrl, iconTextStyle);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.title, model.title) && Intrinsics.areEqual(this.message, model.message) && Intrinsics.areEqual(this.iconUrl, model.iconUrl) && this.iconTextStyle == model.iconTextStyle;
        }

        public final int getIconTextStyle() {
            return this.iconTextStyle;
        }

        @Nullable
        public final String getIconUrl() {
            return this.iconUrl;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getSanitizedMessage() {
            String str = this.message;
            String strReplace$default = str != null ? StringsKt.replace$default(str, "\\n", "\n", false, 4, (Object) null) : null;
            return strReplace$default == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : strReplace$default;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int getViewType() {
            return MenuDisclaimerDA.VIEW_TYPE;
        }

        public final boolean hasAllAttributes() {
            String str;
            String str2;
            String str3 = this.iconUrl;
            return (((str3 == null || str3.length() == 0) && this.iconTextStyle == -1) || (str = this.title) == null || str.length() == 0 || (str2 = this.message) == null || str2.length() == 0) ? false : true;
        }

        public final boolean hasLinkOnContent() {
            String str = this.message;
            if (str != null && str.length() != 0) {
                Matcher matcher = Patterns.WEB_URL.matcher(this.message);
                Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                if (matcher.find()) {
                    return true;
                }
            }
            return false;
        }

        public final boolean hasOnlyText() {
            String str = this.message;
            return !(str == null || str.length() == 0);
        }

        public final boolean hasTitleAndText() {
            String str;
            String str2 = this.title;
            return (str2 == null || str2.length() == 0 || (str = this.message) == null || str.length() == 0) ? false : true;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.message;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.iconUrl;
            return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.iconTextStyle);
        }

        @NotNull
        public String toString() {
            return "Model(title=" + this.title + ", message=" + this.message + ", iconUrl=" + this.iconUrl + ", iconTextStyle=" + this.iconTextStyle + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeString(this.title);
            parcel.writeString(this.message);
            parcel.writeString(this.iconUrl);
            parcel.writeInt(this.iconTextStyle);
        }

        public /* synthetic */ Model(String str, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? -1 : i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Model(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            string = string == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : string;
            String string2 = parcel.readString();
            string2 = string2 == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : string2;
            String string3 = parcel.readString();
            this(string, string2, string3 != null ? string3 : str, parcel.readInt());
        }
    }
}
