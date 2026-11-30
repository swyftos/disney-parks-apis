package com.disney.commerce.hkdlcommercelib.features.collectable.adapter;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceCollectableListCellBinding;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableItem;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableListItem;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import h4.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import v80.k;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\tB/\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableListAdapter;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "onClickPlayButton", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "onClickProgressBar", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class CollectableListAdapter extends HKDLBaseAdapter<CollectableListItem> {
    private final Function1<CollectableListItem, Unit> onClickPlayButton;
    private final Function1<CollectableListItem, Unit> onClickProgressBar;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = HKDLBaseAdapter.$stable;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableListAdapter$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "bindAchievements", C4Constants.LogDomain.DEFAULT, "binding", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceCollectableListCellBinding;", "model", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nCollectableListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectableListAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableListAdapter$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n1869#2,2:51\n*S KotlinDebug\n*F\n+ 1 CollectableListAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableListAdapter$Companion\n*L\n33#1:51,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void bindAchievements(CommerceCollectableListCellBinding binding, CollectableListItem model) {
            binding.collectablesLayout.removeAllViews();
            for (CollectableItem collectableItem : CollectionsKt.take(model.getCollectables(), model.getMaxNumberOfCollectablesShown())) {
                View viewInflate = LayoutInflater.from(binding.collectablesLayout.getContext()).inflate(R.layout.commerce_collectable_badge, (ViewGroup) binding.collectablesLayout, false);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.badgeImageView);
                ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.lockImageView);
                if (collectableItem.isAchieved()) {
                    imageView2.setVisibility(8);
                    String imageUrl = collectableItem.getImageUrl();
                    Intrinsics.checkNotNull(imageView);
                    k.a(imageUrl, imageView, Integer.valueOf(R.drawable.badge_24_3x));
                    imageView.setVisibility(0);
                } else {
                    imageView2.setVisibility(0);
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(h.f(binding.collectablesLayout.getContext().getResources(), R.drawable.badge_24_3x, (Resources.Theme) null));
                }
                binding.collectablesLayout.addView(viewInflate);
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CollectableListAdapter(final Function1<? super CollectableListItem, Unit> function1, final Function1<? super CollectableListItem, Unit> function2) {
        super(false, null, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.adapter.d
            public final Object invoke(Object obj, Object obj2) {
                return CollectableListAdapter._init_$lambda$0((LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        }, null, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.adapter.e
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CollectableListAdapter._init_$lambda$1(function1, function2, (HKDLViewHolder) obj, (CollectableListItem) obj2, ((Integer) obj3).intValue());
            }
        }, 11, null);
        Intrinsics.checkNotNullParameter(function1, "onClickPlayButton");
        Intrinsics.checkNotNullParameter(function2, "onClickProgressBar");
        this.onClickPlayButton = function1;
        this.onClickProgressBar = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a _init_$lambda$0(LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        CommerceCollectableListCellBinding commerceCollectableListCellBindingInflate = CommerceCollectableListCellBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceCollectableListCellBindingInflate, "inflate(...)");
        return commerceCollectableListCellBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(final Function1 function1, final Function1 function2, HKDLViewHolder hKDLViewHolder, final CollectableListItem collectableListItem, int i) {
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(collectableListItem, "model");
        s9.a binding = hKDLViewHolder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceCollectableListCellBinding");
        CommerceCollectableListCellBinding commerceCollectableListCellBinding = (CommerceCollectableListCellBinding) binding;
        String cardImageUrl = collectableListItem.getCardImageUrl();
        ImageView imageView = commerceCollectableListCellBinding.sectionImageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "sectionImageView");
        k.b(cardImageUrl, imageView, (Integer) null, 4, (Object) null);
        INSTANCE.bindAchievements(commerceCollectableListCellBinding, collectableListItem);
        commerceCollectableListCellBinding.sectionName.setText(collectableListItem.getTitle());
        commerceCollectableListCellBinding.playButton.setText(collectableListItem.getPlayButtonText());
        commerceCollectableListCellBinding.playButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.adapter.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function1.invoke(collectableListItem);
            }
        });
        commerceCollectableListCellBinding.progressBar.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.adapter.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function2.invoke(collectableListItem);
            }
        });
        return Unit.INSTANCE;
    }
}
