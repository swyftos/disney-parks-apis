package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.SingleCardItem;
import com.go.disney.disneycruise.athome.model.SingleCardType;
import com.go.disney.disneycruise.widget.CarouselPage;
import com.go.disney.disneycruise.widget.CarouselView;
import com.go.disney.disneycruise.widget.SingleCardView;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: SingleCardDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001d2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001b\u001c\u001dB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001c\u0010\u0017\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/SingleCardDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/SingleCardDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/athome/model/SingleCardItem;", "singleCardListener", "Lcom/go/disney/disneycruise/athome/adapter/delegate/SingleCardDelegate$SingleCardListener;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/SingleCardDelegate$SingleCardListener;)V", "shipName", "", "getShipName", "()Ljava/lang/String;", "setShipName", "(Ljava/lang/String;)V", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "setLifecycleOwner", "(Landroidx/lifecycle/LifecycleOwner;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "SingleCardListener", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class SingleCardDelegate implements Delegate<ViewHolder, SingleCardItem> {
    private static final String CAROUSEL_CONTENT_DESCRIPTION = "%1$s, %2$d of %3$d in list";
    private static final String DISNEY_ADVENTURE = "Disney Adventure";
    private static final String DISNEY_DESTINY = "Disney Destiny";
    private static final String DISNEY_FANTASY = "Disney Fantasy";
    private static final String DISNEY_MAGIC = "Disney Magic";
    private static final String DISNEY_TREASURE = "Disney Treasure";
    private static final String DISNEY_WISH = "Disney Wish";
    private static final String DISNEY_WONDER = "Disney Wonder";
    private LifecycleOwner lifecycleOwner;
    private String shipName;
    private final SingleCardListener singleCardListener;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SingleCardDelegate.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\"\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/SingleCardDelegate$SingleCardListener;", "", "onSingleCardClickedListener", "", "singleCardItem", "Lcom/go/disney/disneycruise/athome/model/SingleCardItem;", "onCarouselClickedListener", "onCarouselClickedItemListener", "carouselTitle", "", "carouselPage", "", "pages", "onEntryPointListener", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface SingleCardListener {
        void onCarouselClickedItemListener(String carouselTitle, int carouselPage, int pages);

        void onCarouselClickedListener();

        void onEntryPointListener();

        void onSingleCardClickedListener(SingleCardItem singleCardItem);
    }

    public SingleCardDelegate(SingleCardListener singleCardListener) {
        Intrinsics.checkNotNullParameter(singleCardListener, "singleCardListener");
        this.singleCardListener = singleCardListener;
    }

    public final String getShipName() {
        return this.shipName;
    }

    public final void setShipName(String str) {
        this.shipName = str;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.lifecycleOwner = lifecycleOwner;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dashboard_single_card, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, SingleCardItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_athome_release(item);
    }

    /* JADX INFO: compiled from: SingleCardDelegate.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0006\u0010\u000e\u001a\u00020\tJ\b\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/SingleCardDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/SingleCardDelegate;Landroid/view/View;)V", "singleCardView", "Lcom/go/disney/disneycruise/widget/SingleCardView;", "bind", "", "item", "Lcom/go/disney/disneycruise/athome/model/SingleCardItem;", "bind$dcl_athome_release", "handleClick", "resumeAnimation", "getDefaultPlaceHolder", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final SingleCardView singleCardView;
        final /* synthetic */ SingleCardDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SingleCardDelegate singleCardDelegate, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = singleCardDelegate;
            Object objFindViewById = view.findViewById(R.id.singleCardView);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.singleCardView = (SingleCardView) objFindViewById;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.go.disney.disneycruise.widget.SingleCardView] */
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
        public final void bind$dcl_athome_release(final SingleCardItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            final ?? r0 = this.singleCardView;
            final SingleCardDelegate singleCardDelegate = this.this$0;
            r0.setHeroTitle(item.getTitle());
            r0.setHeroDescription(item.getDescription());
            r0.setHeroHyperlinkText(item.getLinkTitle());
            r0.setUserInteractionEnabledCarousel(false);
            List<CarouselPage> carouselList = item.getCarouselList();
            if (carouselList != null) {
                if (!carouselList.isEmpty()) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format(Locale.getDefault(), SingleCardDelegate.CAROUSEL_CONTENT_DESCRIPTION, Arrays.copyOf(new Object[]{carouselList.get(0).getTitle(), 1, Integer.valueOf(carouselList.size())}, 3));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    r0.setCarouselContentDescription(str);
                }
                r0.setLifecycleOwner(singleCardDelegate.getLifecycleOwner());
                r0.setImagePlaceholder(getDefaultPlaceHolder());
                r0.showCarouselTitle(false);
                r0.setCarouselPages(carouselList);
                r0.setOnPageChangeListener(new CarouselView.OnCarouselPageListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SingleCardDelegate$ViewHolder$bind$1$1$1
                    @Override // com.go.disney.disneycruise.widget.CarouselView.OnCarouselPageListener
                    public void onPageSelected(int pos, String title, int pages) {
                        SingleCardView singleCardView = r0;
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        String str2 = String.format(Locale.getDefault(), "%1$s, %2$d of %3$d in list", Arrays.copyOf(new Object[]{title, Integer.valueOf(pos), Integer.valueOf(pages)}, 3));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        singleCardView.setCarouselContentDescription(str2);
                        r0.carouselPageAccessibilitySetup(title == null ? "" : title, pos, pages);
                        singleCardDelegate.singleCardListener.onCarouselClickedItemListener(title, pos, pages);
                    }
                });
                r0.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SingleCardDelegate$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.handleClick(item);
                    }
                });
                r0.setOnCarouselClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SingleCardDelegate$ViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.handleClick(item);
                    }
                });
                return;
            }
            r0.setHeroImage(item.getImage());
            r0.setImagePlaceholder(getDefaultPlaceHolder());
            r0.setHeroImageAltText(item.getImageAltText());
            r0.setHeroHyperlink(item.getLinkURL());
            r0.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SingleCardDelegate$ViewHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SingleCardDelegate.ViewHolder.bind$lambda$6$lambda$5$lambda$3(singleCardDelegate, item, view);
                }
            });
            r0.setOnCarouselClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.SingleCardDelegate$ViewHolder$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SingleCardDelegate.ViewHolder.bind$lambda$6$lambda$5$lambda$4(singleCardDelegate, item, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$6$lambda$5$lambda$3(SingleCardDelegate singleCardDelegate, SingleCardItem singleCardItem, View view) {
            singleCardDelegate.singleCardListener.onSingleCardClickedListener(singleCardItem);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$6$lambda$5$lambda$4(SingleCardDelegate singleCardDelegate, SingleCardItem singleCardItem, View view) {
            singleCardDelegate.singleCardListener.onSingleCardClickedListener(singleCardItem);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void handleClick(SingleCardItem item) {
            if (item.getCardType() == SingleCardType.AT_HOME_ENTRY) {
                this.this$0.singleCardListener.onEntryPointListener();
            } else {
                this.this$0.singleCardListener.onCarouselClickedListener();
            }
        }

        public final void resumeAnimation() {
            this.singleCardView.startCarousel();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private final int getDefaultPlaceHolder() {
            String shipName = this.this$0.getShipName();
            if (shipName != null) {
                switch (shipName.hashCode()) {
                    case -1415979277:
                        if (shipName.equals(SingleCardDelegate.DISNEY_WISH)) {
                            return R$drawable.wish_placeholder;
                        }
                        break;
                    case -955169567:
                        if (shipName.equals(SingleCardDelegate.DISNEY_MAGIC)) {
                            return R$drawable.magic_placeholder;
                        }
                        break;
                    case -705716902:
                        if (shipName.equals(SingleCardDelegate.DISNEY_FANTASY)) {
                            return R$drawable.fantasy_placeholder;
                        }
                        break;
                    case -115615676:
                        if (shipName.equals(SingleCardDelegate.DISNEY_ADVENTURE)) {
                            return R$drawable.adventure_placeholder;
                        }
                        break;
                    case 155142907:
                        if (shipName.equals(SingleCardDelegate.DISNEY_TREASURE)) {
                            return R$drawable.treasure_placeholder;
                        }
                        break;
                    case 753939207:
                        if (shipName.equals(SingleCardDelegate.DISNEY_WONDER)) {
                            return R$drawable.wonder_placeholder;
                        }
                        break;
                    case 1933384774:
                        if (shipName.equals(SingleCardDelegate.DISNEY_DESTINY)) {
                            return R$drawable.destiny_placeholder;
                        }
                        break;
                }
            }
            return R$drawable.dream_placeholder;
        }
    }
}
