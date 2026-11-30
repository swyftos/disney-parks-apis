package com.disney.commerce.hkdlcommercelib.features.mypurchase.guest;

import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.navigation.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseProductGuest;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.components.NavbarType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestQRCodeFragment;", "Lcom/disney/commerce/hkdlcommercelib/features/base/BaseRecyclerViewFragment;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "isMax", C4Constants.LogDomain.DEFAULT, "setScreenBrightness", "(Z)V", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "observeViewModel", "onResume", "onPause", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestQRCodeFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestQRCodeFragmentArgs;", "args", C4Constants.LogDomain.DEFAULT, "previousBrightness", "F", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestQRCodeAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "getAdapter", "()Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestQRCodeAdapter;", "adapter", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductGuest;", "getGuest", "()Ljava/util/List;", "guest", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nGuestQRCodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestQRCodeFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestQRCodeFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n*L\n1#1,85:1\n42#2,3:86\n*S KotlinDebug\n*F\n+ 1 GuestQRCodeFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestQRCodeFragment\n*L\n17#1:86,3\n*E\n"})
public final class GuestQRCodeFragment extends BaseRecyclerViewFragment {
    private static final float MAX_BRIGHTNESS = 1.0f;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(GuestQRCodeFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.GuestQRCodeFragment$special$$inlined$navArgs$1
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m179invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });
    private float previousBrightness = MAX_BRIGHTNESS;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.k
        public final Object invoke() {
            return GuestQRCodeFragment.adapter_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final GuestQRCodeAdapter adapter_delegate$lambda$0(GuestQRCodeFragment guestQRCodeFragment) {
        MyPurchaseProductGuest[] guests = guestQRCodeFragment.getArgs().getGuests();
        Intrinsics.checkNotNullExpressionValue(guests, "getGuests(...)");
        return new GuestQRCodeAdapter(ArraysKt.toList(guests).size());
    }

    private final GuestQRCodeFragmentArgs getArgs() {
        return (GuestQRCodeFragmentArgs) this.args.getValue();
    }

    private final List<MyPurchaseProductGuest> getGuest() {
        MyPurchaseProductGuest[] guests = getArgs().getGuests();
        Intrinsics.checkNotNullExpressionValue(guests, "getGuests(...)");
        return ArraysKt.toList(guests);
    }

    private final void setScreenBrightness(boolean isMax) {
        androidx.appcompat.app.d activity = getActivity();
        androidx.appcompat.app.d dVar = activity instanceof androidx.appcompat.app.d ? activity : null;
        if (dVar != null) {
            WindowManager.LayoutParams attributes = dVar.getWindow().getAttributes();
            if (isMax) {
                this.previousBrightness = attributes.screenBrightness;
                attributes.screenBrightness = MAX_BRIGHTNESS;
            } else {
                attributes.screenBrightness = this.previousBrightness;
            }
            dVar.getWindow().setAttributes(attributes);
        }
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    @Override // com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment, com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void observeViewModel() {
        super.observeViewModel();
        getAdapter().submit(getGuest());
    }

    public void onPause() {
        super.onPause();
        setScreenBrightness(false);
    }

    public void onResume() {
        super.onResume();
        setScreenBrightness(true);
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getHKDLToolbar().setNavbarType(new NavbarType.Back(ViewKt.localize((Fragment) this, "my_purchases_detail_qr_code_page_title"), false, null, 6, null));
        RecyclerView recyclerView = getBinding().recyclerView;
        new v().attachToRecyclerView(recyclerView);
        recyclerView.setBackground(requireContext().getDrawable(R.drawable.qrcode_gradient_background));
        recyclerView.setPadding(recyclerView.getResources().getDimensionPixelSize(R.dimen.margin_normal), recyclerView.getResources().getDimensionPixelSize(R.dimen.margin_xxxlarge), recyclerView.getResources().getDimensionPixelSize(R.dimen.margin_xxlarge), 0);
        recyclerView.setClipToPadding(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
    }

    @Override // com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment
    public GuestQRCodeAdapter getAdapter() {
        return (GuestQRCodeAdapter) this.adapter.getValue();
    }
}
