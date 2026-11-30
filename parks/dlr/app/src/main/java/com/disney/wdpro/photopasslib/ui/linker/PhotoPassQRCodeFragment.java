package com.disney.wdpro.photopasslib.ui.linker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.photopasscommons.ext.d;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.domain.PhotoPassQR;
import com.disney.wdpro.photopasslib.ui.linker.manual.PhotoPassIdFormatter;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBrightnessTypes;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001d\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010\u0012J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u00105\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u00109¨\u0006B"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassQRCodeFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "setUpObservers", "processQRCode", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopasslib/domain/PhotoPassQR;", "state", "onUIStateChanged", "(Lcom/disney/wdpro/photopasscommons/ext/m;)V", "photoPassQr", "showQRCode", "(Lcom/disney/wdpro/photopasslib/domain/PhotoPassQR;)V", "", "isLoading", "showLoading", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "isVisibleToUser", "setUserVisibleHint", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkViewModel;", "linkViewModel$delegate", "Lkotlin/Lazy;", "getLinkViewModel", "()Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkViewModel;", "linkViewModel", "qrViewVisible", "Z", "Landroid/widget/TextView;", "qrCodeTextView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loadingProgress", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Landroid/widget/ImageView;", "qrCodeImage", "Landroid/widget/ImageView;", "errorMessageLoadingCode", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassQRCodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassQRCodeFragment.kt\ncom/disney/wdpro/photopasslib/ui/linker/PhotoPassQRCodeFragment\n+ 2 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$2\n*L\n1#1,155:1\n32#2,3:156\n35#2:160\n32#3:159\n*S KotlinDebug\n*F\n+ 1 PhotoPassQRCodeFragment.kt\ncom/disney/wdpro/photopasslib/ui/linker/PhotoPassQRCodeFragment\n*L\n43#1:156,3\n43#1:160\n43#1:159\n*E\n"})
public final class PhotoPassQRCodeFragment extends f {
    private TextView errorMessageLoadingCode;

    /* JADX INFO: renamed from: linkViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy linkViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ui.linker.b
        public final Object invoke() {
            return PhotoPassQRCodeFragment.linkViewModel_delegate$lambda$0(this.a);
        }
    });
    private VistaRadialLoader loadingProgress;
    private ImageView qrCodeImage;
    private TextView qrCodeTextView;
    private boolean qrViewVisible;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassQRCodeFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassQRCodeFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhotoPassQRCodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassQRCodeFragment.kt\ncom/disney/wdpro/photopasslib/ui/linker/PhotoPassQRCodeFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final PhotoPassQRCodeFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            PhotoPassQRCodeFragment photoPassQRCodeFragment = new PhotoPassQRCodeFragment();
            photoPassQRCodeFragment.setArguments(params);
            return photoPassQRCodeFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.linker.PhotoPassQRCodeFragment$setUpObservers$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<m<? extends PhotoPassQR>, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, PhotoPassQRCodeFragment.class, "onUIStateChanged", "onUIStateChanged(Lcom/disney/wdpro/photopasscommons/ext/PhotoPassUIState;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((m<PhotoPassQR>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(m<PhotoPassQR> mVar) {
            Intrinsics.checkNotNullParameter(mVar, "p0");
            ((PhotoPassQRCodeFragment) ((CallableReference) this).receiver).onUIStateChanged(mVar);
        }
    }

    private final PhotoPassLinkViewModel getLinkViewModel() {
        return (PhotoPassLinkViewModel) this.linkViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoPassLinkViewModel linkViewModel_delegate$lambda$0(PhotoPassQRCodeFragment photoPassQRCodeFragment) {
        return (PhotoPassLinkViewModel) v1.d(photoPassQRCodeFragment, photoPassQRCodeFragment.getViewModelFactory()).a(PhotoPassLinkViewModel.class);
    }

    @JvmStatic
    @NotNull
    public static final PhotoPassQRCodeFragment newInstance(@NotNull Bundle bundle) {
        return INSTANCE.newInstance(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUIStateChanged(m<PhotoPassQR> state) {
        if (state instanceof m.b) {
            showLoading(true);
            return;
        }
        if (state instanceof m.c) {
            showLoading(false);
            showQRCode((PhotoPassQR) ((m.c) state).a());
        } else if (state instanceof m.a) {
            showLoading(false);
            TextView textView = this.errorMessageLoadingCode;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorMessageLoadingCode");
                textView = null;
            }
            r.g(textView, false, 0L, 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processQRCode() {
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            PhotoPassExtensionsUtils.changeBrightness(activity, PhotoPassBrightnessTypes.INCREASE);
        }
        getLinkViewModel().fetchQRCode();
    }

    private final void setUpObservers() {
        d.b(this, getLinkViewModel().getQrCodeUIState(), new AnonymousClass1(this));
    }

    private final void showLoading(boolean isLoading) {
        View view;
        View view2;
        if (isLoading) {
            VistaRadialLoader vistaRadialLoader = this.loadingProgress;
            if (vistaRadialLoader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingProgress");
                vistaRadialLoader = null;
            }
            vistaRadialLoader.u();
            View view3 = this.loadingProgress;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingProgress");
                view2 = null;
            } else {
                view2 = view3;
            }
            r.g(view2, false, 0L, 3, (Object) null);
            return;
        }
        VistaRadialLoader vistaRadialLoader2 = this.loadingProgress;
        if (vistaRadialLoader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingProgress");
            vistaRadialLoader2 = null;
        }
        vistaRadialLoader2.stop();
        View view4 = this.loadingProgress;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingProgress");
            view = null;
        } else {
            view = view4;
        }
        r.d(view, false, 0L, 3, (Object) null);
    }

    private final void showQRCode(PhotoPassQR photoPassQr) {
        ImageView imageView;
        TextView textView;
        TextView textView2 = this.qrCodeTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeTextView");
            textView2 = null;
        }
        textView2.setText(new PhotoPassIdFormatter(4, 4).format(photoPassQr.getPhotoPassId()));
        ImageView imageView2 = this.qrCodeImage;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeImage");
            imageView = null;
        } else {
            imageView = imageView2;
        }
        imageView.setImageBitmap(photoPassQr.getBitmapQR());
        r.g(imageView, false, 0L, 3, (Object) null);
        TextView textView3 = this.errorMessageLoadingCode;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorMessageLoadingCode");
            textView = null;
        } else {
            textView = textView3;
        }
        r.d(textView, false, 0L, 3, (Object) null);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsTrackActions.LINKING;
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
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) application).getPhotoPassComponent().inject(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.frag_qrcode_generator, container, false);
    }

    public void onPause() {
        super.onPause();
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            PhotoPassExtensionsUtils.changeBrightness(activity, PhotoPassBrightnessTypes.RESTORE);
        }
    }

    public void onResume() {
        super.onResume();
        if (this.qrViewVisible) {
            processQRCode();
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R.id.qrCodeText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.qrCodeTextView = (TextView) viewFindViewById;
        VistaRadialLoader vistaRadialLoaderFindViewById = view.findViewById(R.id.loadingProgress);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
        this.loadingProgress = vistaRadialLoaderFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.qrCodeImage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.qrCodeImage = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.errorMessageLoadingCode);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.errorMessageLoadingCode = (TextView) viewFindViewById3;
        VistaRadialLoader vistaRadialLoader = this.loadingProgress;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingProgress");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.i(new g((String) null, (i) null, h.MEDIUM, (com.disney.wdpro.support.radial_spinner.f) null, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, ProfilePreference.UPDATE_PROFILE_REQUEST_CODE, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("Loader", PhotoPassQRCodeFragment.class.getSimpleName(), t.c.PHOTOPASS, (t.b) null, (Map) null, 24, (DefaultConstructorMarker) null));
        setUpObservers();
    }

    public void setUserVisibleHint(boolean isVisibleToUser) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(isVisibleToUser);
        this.qrViewVisible = isVisibleToUser;
        if (getView() != null && this.qrViewVisible) {
            requireView().post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ui.linker.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.processQRCode();
                }
            });
            return;
        }
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            PhotoPassExtensionsUtils.changeBrightness(activity, PhotoPassBrightnessTypes.RESTORE);
        }
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
