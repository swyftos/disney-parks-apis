package com.disney.wdpro.photopasslib.ar_plus.unlock.presentation.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.unlock.presentation.ui.ARPlusUnlockView;
import com.disney.wdpro.photopasslib.databinding.ArPlusLensUnlockModalBinding;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.profile_ui.identity.model.IdentityToken;
import java.util.Set;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0002J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\rJ\u0006\u0010\u0016\u001a\u00020\u000fJ\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0013J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0012R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/unlock/presentation/ui/ARPlusUnlockView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/photopasslib/databinding/ArPlusLensUnlockModalBinding;", "unlockListener", "Lcom/disney/wdpro/photopasslib/ar_plus/unlock/presentation/ui/ARPlusUnlockView$ARPlusUnlockListener;", "itemsInit", "", "createButtonCopySortedMap", "Ljava/util/SortedMap;", "", "", "setUnlockListener", "arPlusUnlockListener", "showUnlockModal", "updateUnlockLensIcon", "lensIconUri", "updateUnlockButtonCopy", "lensUnlockedSeconds", "ARPlusUnlockListener", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ARPlusUnlockView extends ConstraintLayout {
    public static final int $stable = 8;

    @Nullable
    private ARPlusUnlockListener unlockListener;

    @NotNull
    private ArPlusLensUnlockModalBinding viewBinding;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/unlock/presentation/ui/ARPlusUnlockView$ARPlusUnlockListener;", "", "unlockLens", "", "dismissUnlockModal", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ARPlusUnlockListener {
        void dismissUnlockModal();

        void unlockLens();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ARPlusUnlockView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final SortedMap<Long, String> createButtonCopySortedMap() {
        return MapsKt.sortedMapOf(new Pair[]{TuplesKt.to(0L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_to_use))), TuplesKt.to(60L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_60_seconds))), TuplesKt.to(300L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_5_minutes))), TuplesKt.to(900L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_15_minutes))), TuplesKt.to(Long.valueOf(IdentityToken.HIGH_TRUST_TTL), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_30_minutes))), TuplesKt.to(3600L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_1_hour))), TuplesKt.to(5400L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_90_minutes))), TuplesKt.to(10800L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_3_hours))), TuplesKt.to(21600L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_6_hours))), TuplesKt.to(43200L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_12_hours))), TuplesKt.to(86400L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_24_hours))), TuplesKt.to(172800L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_48_hours))), TuplesKt.to(432000L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_5_days))), TuplesKt.to(Long.valueOf(IdentityToken.MEDIUM_TRUST_TTL), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_1_week))), TuplesKt.to(1209600L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_2_weeks))), TuplesKt.to(2678400L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_1_month))), TuplesKt.to(5356800L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_60_days))), TuplesKt.to(8035200L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_90_days))), TuplesKt.to(15768000L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_6_months))), TuplesKt.to(31622400L, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_unlock_for_1_year)))});
    }

    private final void itemsInit() {
        this.viewBinding.unlockLensModalButton.setOnClickListener(new View.OnClickListener() { // from class: s40.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ARPlusUnlockView.itemsInit$lambda$0(this.a, view);
            }
        });
        this.viewBinding.unlockLensCloseButton.setOnClickListener(new View.OnClickListener() { // from class: s40.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ARPlusUnlockView.itemsInit$lambda$1(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void itemsInit$lambda$0(ARPlusUnlockView aRPlusUnlockView, View view) {
        ARPlusUnlockListener aRPlusUnlockListener = aRPlusUnlockView.unlockListener;
        if (aRPlusUnlockListener != null) {
            aRPlusUnlockListener.unlockLens();
        }
        r.d(aRPlusUnlockView, false, 0L, 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void itemsInit$lambda$1(ARPlusUnlockView aRPlusUnlockView, View view) {
        ARPlusUnlockListener aRPlusUnlockListener = aRPlusUnlockView.unlockListener;
        if (aRPlusUnlockListener != null) {
            aRPlusUnlockListener.dismissUnlockModal();
        }
        r.d(aRPlusUnlockView, false, 0L, 3, (Object) null);
    }

    public final void setUnlockListener(@NotNull ARPlusUnlockListener arPlusUnlockListener) {
        Intrinsics.checkNotNullParameter(arPlusUnlockListener, "arPlusUnlockListener");
        this.unlockListener = arPlusUnlockListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showUnlockModal() {
        r.g(this, false, 0L, 3, (Object) null);
    }

    public final void updateUnlockButtonCopy(long lensUnlockedSeconds) {
        SortedMap<Long, String> sortedMapCreateButtonCopySortedMap = createButtonCopySortedMap();
        int size = sortedMapCreateButtonCopySortedMap.keySet().size();
        int i = 0;
        while (i < size) {
            Set<Long> setKeySet = sortedMapCreateButtonCopySortedMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Long l = (Long) CollectionsKt.elementAt(setKeySet, i);
            if (i == sortedMapCreateButtonCopySortedMap.keySet().size() - 1) {
                this.viewBinding.unlockLensModalButton.setText(sortedMapCreateButtonCopySortedMap.get(l));
                return;
            }
            Set<Long> setKeySet2 = sortedMapCreateButtonCopySortedMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            i++;
            Long l2 = (Long) CollectionsKt.elementAt(setKeySet2, i);
            Intrinsics.checkNotNull(l);
            long jLongValue = l.longValue();
            Intrinsics.checkNotNull(l2);
            if (lensUnlockedSeconds < l2.longValue() && jLongValue <= lensUnlockedSeconds) {
                this.viewBinding.unlockLensModalButton.setText(sortedMapCreateButtonCopySortedMap.get(l));
                return;
            }
        }
    }

    public final void updateUnlockLensIcon(@NotNull String lensIconUri) {
        Intrinsics.checkNotNullParameter(lensIconUri, "lensIconUri");
        ImageView imageView = this.viewBinding.unlockLensIcon;
        Intrinsics.checkNotNullExpressionValue(imageView, "unlockLensIcon");
        PhotoPassExtensionsUtils.loadImageMedia$default(imageView, lensIconUri, null, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ARPlusUnlockView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ARPlusUnlockView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ArPlusLensUnlockModalBinding arPlusLensUnlockModalBindingInflate = ArPlusLensUnlockModalBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(arPlusLensUnlockModalBindingInflate, "inflate(...)");
        this.viewBinding = arPlusLensUnlockModalBindingInflate;
        itemsInit();
    }

    public /* synthetic */ ARPlusUnlockView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
