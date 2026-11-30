package com.disney.wdpro.photopasslib.vpw;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.databinding.PpVpwSelectPhotosConfirmationDialogBinding;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/PhotoPassVPWConfirmationDialog;", "Landroidx/fragment/app/l;", "<init>", "()V", "", "setUpUI", "setUpListeners", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/databinding/PpVpwSelectPhotosConfirmationDialogBinding;", "binding$delegate", "Lcom/disney/wdpro/photopasscommons/ext/i;", "getBinding", "()Lcom/disney/wdpro/photopasslib/databinding/PpVpwSelectPhotosConfirmationDialogBinding;", "binding", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;", "galleryViewModel$delegate", "Lkotlin/Lazy;", "getGalleryViewModel", "()Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;", "galleryViewModel", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPhotoPassVPWConfirmationDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassVPWConfirmationDialog.kt\ncom/disney/wdpro/photopasslib/vpw/PhotoPassVPWConfirmationDialog\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 5 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n*L\n1#1,96:1\n27#2:97\n1#3:98\n23#4,3:99\n26#4:103\n23#5:102\n*S KotlinDebug\n*F\n+ 1 PhotoPassVPWConfirmationDialog.kt\ncom/disney/wdpro/photopasslib/vpw/PhotoPassVPWConfirmationDialog\n*L\n44#1:97\n33#1:99,3\n33#1:103\n33#1:102\n*E\n"})
public final class PhotoPassVPWConfirmationDialog extends androidx.fragment.app.l implements TraceFieldInterface {

    @NotNull
    private static final String ATTRACTIONS_PARAM = "attractions_param";
    public Trace _nr_trace;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final com.disney.wdpro.photopasscommons.ext.i binding = com.disney.wdpro.photopasscommons.ext.g.b(this, PhotoPassVPWConfirmationDialog$binding$2.INSTANCE);

    /* JADX INFO: renamed from: galleryViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy galleryViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.vpw.c0
        public final Object invoke() {
            return PhotoPassVPWConfirmationDialog.galleryViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(PhotoPassVPWConfirmationDialog.class, "binding", "getBinding()Lcom/disney/wdpro/photopasslib/databinding/PpVpwSelectPhotosConfirmationDialogBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/PhotoPassVPWConfirmationDialog$Companion;", "", "<init>", "()V", "ATTRACTIONS_PARAM", "", "newInstance", "Lcom/disney/wdpro/photopasslib/vpw/PhotoPassVPWConfirmationDialog;", "attractions", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhotoPassVPWConfirmationDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassVPWConfirmationDialog.kt\ncom/disney/wdpro/photopasslib/vpw/PhotoPassVPWConfirmationDialog$Companion\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,96:1\n37#2,2:97\n*S KotlinDebug\n*F\n+ 1 PhotoPassVPWConfirmationDialog.kt\ncom/disney/wdpro/photopasslib/vpw/PhotoPassVPWConfirmationDialog$Companion\n*L\n89#1:97,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Serializable, java.lang.Object[]] */
        @NotNull
        public final PhotoPassVPWConfirmationDialog newInstance(@NotNull List<AttractionPreviewWall> attractions) {
            Intrinsics.checkNotNullParameter(attractions, "attractions");
            PhotoPassVPWConfirmationDialog photoPassVPWConfirmationDialog = new PhotoPassVPWConfirmationDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable(PhotoPassVPWConfirmationDialog.ATTRACTIONS_PARAM, attractions.toArray(new AttractionPreviewWall[0]));
            photoPassVPWConfirmationDialog.setArguments(bundle);
            return photoPassVPWConfirmationDialog;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GalleryViewModel galleryViewModel_delegate$lambda$0(PhotoPassVPWConfirmationDialog photoPassVPWConfirmationDialog) {
        androidx.fragment.app.r rVarRequireActivity = photoPassVPWConfirmationDialog.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (GalleryViewModel) v1.f(rVarRequireActivity, photoPassVPWConfirmationDialog.getViewModelFactory()).a(GalleryViewModel.class);
    }

    private final PpVpwSelectPhotosConfirmationDialogBinding getBinding() {
        return (PpVpwSelectPhotosConfirmationDialogBinding) this.binding.c(this, $$delegatedProperties[0]);
    }

    private final GalleryViewModel getGalleryViewModel() {
        return (GalleryViewModel) this.galleryViewModel.getValue();
    }

    private final void setUpListeners() {
        getBinding().btnDismiss.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.vpw.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.dismiss();
            }
        });
        getBinding().btnSelectPhotos.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.vpw.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoPassVPWConfirmationDialog.setUpListeners$lambda$1(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$1(PhotoPassVPWConfirmationDialog photoPassVPWConfirmationDialog, View view) {
        photoPassVPWConfirmationDialog.dismiss();
        photoPassVPWConfirmationDialog.getGalleryViewModel().navigateToVPW();
    }

    private final void setUpUI() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(ATTRACTIONS_PARAM) : null;
        AttractionPreviewWall[] attractionPreviewWallArr = serializable instanceof AttractionPreviewWall[] ? (AttractionPreviewWall[]) serializable : null;
        if (attractionPreviewWallArr != null) {
            if (!(attractionPreviewWallArr.length == 0)) {
                int size = 0;
                for (AttractionPreviewWall attractionPreviewWall : attractionPreviewWallArr) {
                    size += attractionPreviewWall.getAttractionPreviewWallMedia().size();
                }
                getBinding().tvDescription.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(getResources().getQuantityString(R.plurals.apw_alert_body_plurals, size), ((AttractionPreviewWall) ArraysKt.first(attractionPreviewWallArr)).getAttraction()));
            }
            getBinding().btnDismiss.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getResources().getString(R.string.vpw_confirmation_dialog_dismiss_cta)));
            getBinding().btnSelectPhotos.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getResources().getString(R.string.vpw_confirmation_dialog_select_cta)));
        }
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("PhotoPassVPWConfirmationDialog");
        try {
            TraceMachine.enterMethod(this._nr_trace, "PhotoPassVPWConfirmationDialog#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "PhotoPassVPWConfirmationDialog#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        TraceMachine.exitMethod();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "PhotoPassVPWConfirmationDialog#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "PhotoPassVPWConfirmationDialog#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.pp_vpw_select_photos_confirmation_dialog, container, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onStart() {
        Window window;
        Window window2;
        super.onStart();
        Context context = getContext();
        if (context != null) {
            Dialog dialog = getDialog();
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                window2.setLayout(context.getResources().getDisplayMetrics().widthPixels - (((int) getResources().getDimension(R.dimen.vpw_confirmation_dialog_horizontal_container_margin)) * 2), -2);
            }
            Dialog dialog2 = getDialog();
            if (dialog2 == null || (window = dialog2.getWindow()) == null) {
                return;
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        setUpUI();
        setUpListeners();
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
