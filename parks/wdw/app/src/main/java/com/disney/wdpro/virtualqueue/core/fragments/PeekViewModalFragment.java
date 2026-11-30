package com.disney.wdpro.virtualqueue.core.fragments;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.databinding.VqCommonBarcodePeekviewBinding;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegate;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegateKt;
import com.disney.wdpro.virtualqueue.ui.redeem.QRCodeHelper;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001d\u0010,\u001a\u0004\u0018\u00010'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/PeekViewModalFragment;", "Lcom/google/android/material/bottomsheet/b;", "Ldagger/android/h;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Ldagger/android/b;", "", "androidInjector", "()Ldagger/android/b;", "Ldagger/android/f;", "Ldagger/android/f;", "getAndroidInjector", "()Ldagger/android/f;", "setAndroidInjector", "(Ldagger/android/f;)V", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "getVqThemer", "()Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "setVqThemer", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "Lcom/disney/wdpro/virtualqueue/databinding/VqCommonBarcodePeekviewBinding;", "binding$delegate", "Lcom/disney/wdpro/virtualqueue/ui/common/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqCommonBarcodePeekviewBinding;", "binding", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PeekViewModalFragment extends com.google.android.material.bottomsheet.b implements dagger.android.h {

    @Inject
    public dagger.android.f<Object> androidInjector;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, PeekViewModalFragment$binding$2.INSTANCE);

    @Inject
    public VirtualQueueThemer vqThemer;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(PeekViewModalFragment.class, "binding", "getBinding()Lcom/disney/wdpro/virtualqueue/databinding/VqCommonBarcodePeekviewBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/PeekViewModalFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/virtualqueue/core/fragments/PeekViewModalFragment;", VirtualQueueConstants.GUEST_NAME_PARAM, "", FragmentConstants.SWID_COPY, "instructions", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final PeekViewModalFragment newInstance(@NotNull String guestName, @NotNull String swid, @NotNull String instructions) {
            Intrinsics.checkNotNullParameter(guestName, VirtualQueueConstants.GUEST_NAME_PARAM);
            Intrinsics.checkNotNullParameter(swid, FragmentConstants.SWID_COPY);
            Intrinsics.checkNotNullParameter(instructions, "instructions");
            PeekViewModalFragment peekViewModalFragment = new PeekViewModalFragment();
            Bundle bundle = new Bundle();
            bundle.putString(VirtualQueueConstants.GUEST_NAME_PARAM, guestName);
            bundle.putString(VirtualQueueConstants.GUEST_SWID_PARAM, swid);
            bundle.putString(VirtualQueueConstants.PEEK_VIEW_INSTRUCTIONS_PARAM, instructions);
            peekViewModalFragment.setArguments(bundle);
            return peekViewModalFragment;
        }

        private Companion() {
        }
    }

    private final VqCommonBarcodePeekviewBinding getBinding() {
        return (VqCommonBarcodePeekviewBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    @JvmStatic
    @NotNull
    public static final PeekViewModalFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        return INSTANCE.newInstance(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(PeekViewModalFragment peekViewModalFragment) {
        Window window;
        View decorView;
        Window window2;
        View decorView2;
        Dialog dialog = peekViewModalFragment.getDialog();
        View viewFindViewById = null;
        View viewFindViewById2 = (dialog == null || (window2 = dialog.getWindow()) == null || (decorView2 = window2.getDecorView()) == null) ? null : decorView2.findViewById(qa0.g.design_bottom_sheet);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setAccessibilityTraversalBefore(qa0.g.touch_outside);
        }
        Dialog dialog2 = peekViewModalFragment.getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            viewFindViewById = decorView.findViewById(qa0.g.touch_outside);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setImportantForAccessibility(1);
            viewFindViewById.setAccessibilityTraversalAfter(qa0.g.design_bottom_sheet);
            com.disney.wdpro.support.util.b.C(viewFindViewById, new String[]{VirtualQueueThemer.getString$default(peekViewModalFragment.getVqThemer(), VQStringType.CommonDimmedViewAccessibility, null, false, 6, null)});
        }
    }

    @NotNull
    public dagger.android.b<Object> androidInjector() {
        return getAndroidInjector();
    }

    @NotNull
    public final dagger.android.f<Object> getAndroidInjector() {
        dagger.android.f<Object> fVar = this.androidInjector;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("androidInjector");
        return null;
    }

    @NotNull
    public final VirtualQueueThemer getVqThemer() {
        VirtualQueueThemer virtualQueueThemer = this.vqThemer;
        if (virtualQueueThemer != null) {
            return virtualQueueThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vqThemer");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        dagger.android.support.a.b(this);
        super/*androidx.fragment.app.l*/.onAttach(context);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.vq_common_barcode_peekview, container, false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        TextView textView;
        TextView textView2;
        VqCommonBarcodePeekviewBinding binding;
        ImageView imageView;
        ImageView imageView2;
        TextView textView3;
        TextView textView4;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(VirtualQueueConstants.GUEST_SWID_PARAM, null) : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(VirtualQueueConstants.GUEST_NAME_PARAM, null) : null;
        Bundle arguments3 = getArguments();
        String string3 = arguments3 != null ? arguments3.getString(VirtualQueueConstants.PEEK_VIEW_INSTRUCTIONS_PARAM, null) : null;
        VqCommonBarcodePeekviewBinding binding2 = getBinding();
        if (binding2 != null && (textView4 = binding2.guestNameTextView) != null) {
            textView4.setText(string2);
        }
        VqCommonBarcodePeekviewBinding binding3 = getBinding();
        if (binding3 != null && (textView3 = binding3.instructionalTextView) != null) {
            textView3.setText(string3);
        }
        VqCommonBarcodePeekviewBinding binding4 = getBinding();
        if (binding4 != null && (imageView2 = binding4.barcodeImageView) != null) {
            imageView2.setContentDescription(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CommonQRCodeAccessibility, null, false, 6, null));
        }
        if (string2 == null || StringsKt.isBlank(string2)) {
            VqCommonBarcodePeekviewBinding binding5 = getBinding();
            if (binding5 != null && (textView2 = binding5.guestNameTextView) != null) {
                textView2.setVisibility(4);
            }
            VqCommonBarcodePeekviewBinding binding6 = getBinding();
            if (binding6 != null && (textView = binding6.guestNameTextView) != null) {
                textView.setHeight(0);
            }
        }
        Bitmap bitmapCreateQRImage = string != null ? new QRCodeHelper().createQRImage(string, getResources().getDimensionPixelSize(R.dimen.vq_peekview_qrcode_width), getResources().getDimensionPixelSize(R.dimen.vq_peekview_qrcode_height)) : null;
        if (bitmapCreateQRImage != null && (binding = getBinding()) != null && (imageView = binding.barcodeImageView) != null) {
            imageView.setImageBitmap(bitmapCreateQRImage);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setTitle(" ");
        }
        View view2 = getView();
        if (view2 != null) {
            view2.post(new Runnable() { // from class: com.disney.wdpro.virtualqueue.core.fragments.y
                @Override // java.lang.Runnable
                public final void run() {
                    PeekViewModalFragment.onViewCreated$lambda$3(this.a);
                }
            });
        }
    }

    public final void setAndroidInjector(@NotNull dagger.android.f<Object> fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.androidInjector = fVar;
    }

    public final void setVqThemer(@NotNull VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "<set-?>");
        this.vqThemer = virtualQueueThemer;
    }
}
