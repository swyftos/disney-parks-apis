package co.ujet.android.smartaction.ui.photo.selected;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.chat.BottomSheetUtil;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.clean.presentation.psa.PsaPresenter;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.libs.graffiti.Graffiti;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.extensions.BaseDialogeBuilderExtensionsKt;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.helper.SmartActionResultsDelegate;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.routers.SmartActionRouter;
import co.ujet.android.smartaction.ui.photo.source.PhotoSourceDialogFragment;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u0005\u0006\u0007\bB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\t"}, d2 = {"Lco/ujet/android/smartaction/ui/photo/selected/PhotoSelectedDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/smartaction/ui/photo/selected/PhotoSelectedContract$View;", "<init>", "()V", "Companion", "ImageAdapter", "RemoveClickListener", "ViewHolder", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPhotoSelectedDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSelectedDialogFragment.kt\nco/ujet/android/smartaction/ui/photo/selected/PhotoSelectedDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
public final class PhotoSelectedDialogFragment extends BaseDialogFragment implements PhotoSelectedContract.View {
    public PhotoSelectedPresenter o;
    public GridView p;
    public FancyButton q;
    public FancyButton r;
    public ImageAdapter s;
    public String t = "";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/smartaction/ui/photo/selected/PhotoSelectedDialogFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/ui/photo/selected/PhotoSelectedDialogFragment$ImageAdapter;", "Landroid/widget/BaseAdapter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nPhotoSelectedDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSelectedDialogFragment.kt\nco/ujet/android/smartaction/ui/photo/selected/PhotoSelectedDialogFragment$ImageAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,196:1\n315#2:197\n329#2,4:198\n316#2:202\n*S KotlinDebug\n*F\n+ 1 PhotoSelectedDialogFragment.kt\nco/ujet/android/smartaction/ui/photo/selected/PhotoSelectedDialogFragment$ImageAdapter\n*L\n155#1:197\n155#1:198,4\n155#1:202\n*E\n"})
    public final class ImageAdapter extends BaseAdapter {
        public final Context a;
        public final LayoutInflater b;
        public final /* synthetic */ PhotoSelectedDialogFragment c;

        public ImageAdapter(PhotoSelectedDialogFragment photoSelectedDialogFragment, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.c = photoSelectedDialogFragment;
            this.a = context;
            Object systemService = context.getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            this.b = (LayoutInflater) systemService;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            PhotoSelectedPresenter photoSelectedPresenter = this.c.o;
            if (photoSelectedPresenter != null) {
                return photoSelectedPresenter.b().size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            PhotoSelectedPresenter photoSelectedPresenter = this.c.o;
            if (photoSelectedPresenter != null) {
                return (MediaFile) photoSelectedPresenter.b().get(i);
            }
            return null;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            MediaFile mediaFile;
            Integer localId;
            PhotoSelectedPresenter photoSelectedPresenter = this.c.o;
            if (photoSelectedPresenter == null || (mediaFile = (MediaFile) photoSelectedPresenter.b().get(i)) == null || (localId = mediaFile.getLocalId()) == null) {
                return 0L;
            }
            return localId.intValue();
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            ViewHolder viewHolder;
            AbsListView.LayoutParams layoutParams;
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            if (view == null) {
                View viewInflate = this.b.inflate(R.layout.ujet_layout_photo_request, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
                view = (RelativeLayout) viewInflate;
                GridView gridView = this.c.p;
                if (gridView != null) {
                    int columnWidth = gridView.getColumnWidth();
                    layoutParams = new AbsListView.LayoutParams(columnWidth, columnWidth, -1);
                } else {
                    layoutParams = null;
                }
                view.setLayoutParams(layoutParams);
                viewHolder = new ViewHolder();
                viewHolder.a = (ImageView) view.findViewById(R.id.imageView);
                viewHolder.b = (ImageButton) view.findViewById(R.id.removeButton);
                RemoveClickListener removeClickListener = new RemoveClickListener(this.c, this);
                viewHolder.c = removeClickListener;
                ImageButton imageButton = viewHolder.b;
                if (imageButton != null) {
                    imageButton.setOnClickListener(removeClickListener);
                }
                view.setTag(viewHolder);
            } else {
                Object tag = view.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type co.ujet.android.smartaction.ui.photo.selected.PhotoSelectedDialogFragment.ViewHolder");
                viewHolder = (ViewHolder) tag;
            }
            PhotoSelectedPresenter photoSelectedPresenter = this.c.o;
            MediaFile mediaFile = photoSelectedPresenter != null ? (MediaFile) photoSelectedPresenter.b().get(i) : null;
            if (mediaFile != null) {
                RemoveClickListener removeClickListener2 = viewHolder.c;
                if (removeClickListener2 != null) {
                    Integer localId = mediaFile.getLocalId();
                    removeClickListener2.b = localId != null ? localId.intValue() : 0;
                }
                ImageView imageView = viewHolder.a;
                if (imageView != null) {
                    if (Degrees.a(Degrees.a(this.a))) {
                        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                        if (layoutParams2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams2.height = (int) DesignUtil.dpToPx(this.a, 130);
                        layoutParams2.width = (int) DesignUtil.dpToPx(this.a, 130);
                        RelativeLayout.LayoutParams layoutParams3 = layoutParams2 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams2 : null;
                        if (layoutParams3 != null) {
                            layoutParams3.addRule(14);
                        }
                        imageView.setLayoutParams(layoutParams2);
                    }
                    Graffiti.INSTANCE.with(this.a).from(mediaFile.getThumbnailFilename()).diskCache(false).into(imageView);
                    imageView.setContentDescription(mediaFile.getOriginalFilename());
                    AccessibilityUtil.INSTANCE.addImageRole(imageView);
                }
            }
            return view;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/ui/photo/selected/PhotoSelectedDialogFragment$RemoveClickListener;", "Landroid/view/View$OnClickListener;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class RemoveClickListener implements View.OnClickListener {
        public final ImageAdapter a;
        public int b;
        public final /* synthetic */ PhotoSelectedDialogFragment c;

        public RemoveClickListener(PhotoSelectedDialogFragment photoSelectedDialogFragment, ImageAdapter imageAdapter) {
            Intrinsics.checkNotNullParameter(imageAdapter, "adapter");
            this.c = photoSelectedDialogFragment;
            this.a = imageAdapter;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNullParameter(view, "v");
            PhotoSelectedPresenter photoSelectedPresenter = this.c.o;
            if (photoSelectedPresenter != null) {
                int i = this.b;
                Lazy lazy = SmartActionManager.a;
                SmartActionManager.a(SmartActionType.PHOTO, i);
                photoSelectedPresenter.c();
                if (photoSelectedPresenter.b.isActive()) {
                    photoSelectedPresenter.b.H();
                }
            }
            this.a.notifyDataSetChanged();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/ui/photo/selected/PhotoSelectedDialogFragment$ViewHolder;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class ViewHolder {
        public ImageView a;
        public ImageButton b;
        public RemoveClickListener c;
    }

    @Keep
    public PhotoSelectedDialogFragment() {
    }

    public static final void b(PhotoSelectedDialogFragment photoSelectedDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(photoSelectedDialogFragment, "this$0");
        PhotoSelectedPresenter photoSelectedPresenter = photoSelectedDialogFragment.o;
        if (photoSelectedPresenter != null) {
            SmartActionManager.b("photo");
            photoSelectedPresenter.a();
        }
    }

    public static final void c(PhotoSelectedDialogFragment photoSelectedDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(photoSelectedDialogFragment, "this$0");
        PhotoSelectedPresenter photoSelectedPresenter = photoSelectedDialogFragment.o;
        if (photoSelectedPresenter == null || !photoSelectedPresenter.b.isActive()) {
            return;
        }
        photoSelectedPresenter.b.a(false);
        photoSelectedPresenter.b.i0();
    }

    @Override // co.ujet.android.smartaction.ui.photo.selected.PhotoSelectedContract.View
    public final void H() {
        ImageAdapter imageAdapter = this.s;
        if (imageAdapter != null) {
            imageAdapter.notifyDataSetChanged();
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        PhotoSelectedPresenter photoSelectedPresenter = this.o;
        if (photoSelectedPresenter != null) {
            SmartActionManager.b("photo");
            photoSelectedPresenter.a();
        }
    }

    @Override // co.ujet.android.smartaction.ui.photo.selected.PhotoSelectedContract.View
    public final void M(boolean z) {
        FancyButton fancyButton = this.r;
        if (fancyButton == null) {
            return;
        }
        fancyButton.setEnabled(z);
    }

    @Override // co.ujet.android.smartaction.ui.photo.selected.PhotoSelectedContract.View
    public final void a(boolean z) {
        FragmentActivity activity;
        dismiss();
        if (!z || (activity = getActivity()) == null) {
            return;
        }
        SmartActionRouter.a(activity);
    }

    @Override // co.ujet.android.smartaction.ui.photo.selected.PhotoSelectedContract.View
    public final void g(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (z) {
            FancyButton fancyButton = this.q;
            UjetStyle ujetStyleO = O();
            if (fancyButton != null) {
                UjetViewStyler.stylePrimaryButton(ujetStyleO, fancyButton);
            }
            FancyButton fancyButton2 = this.q;
            if (fancyButton2 != null) {
                fancyButton2.setText(context.getString(R.string.ujet_common_send));
            }
            FancyButton fancyButton3 = this.q;
            if (fancyButton3 != null) {
                fancyButton3.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.photo.selected.PhotoSelectedDialogFragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PhotoSelectedDialogFragment.a(this.f$0, view);
                    }
                });
                return;
            }
            return;
        }
        FancyButton fancyButton4 = this.q;
        UjetStyle ujetStyleO2 = O();
        if (fancyButton4 != null) {
            UjetViewStyler.styleInvertedButton(ujetStyleO2, fancyButton4);
        }
        FancyButton fancyButton5 = this.q;
        if (fancyButton5 != null) {
            fancyButton5.setText(context.getString(R.string.ujet_common_cancel));
        }
        FancyButton fancyButton6 = this.q;
        if (fancyButton6 != null) {
            fancyButton6.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.photo.selected.PhotoSelectedDialogFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhotoSelectedDialogFragment.b(this.f$0, view);
                }
            });
        }
    }

    @Override // co.ujet.android.smartaction.ui.photo.selected.PhotoSelectedContract.View
    public final void i0() {
        String str = this.t;
        Intrinsics.checkNotNullParameter(str, "smartActionType");
        PhotoSourceDialogFragment photoSourceDialogFragment = new PhotoSourceDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ujet_smart_action_type", str);
        photoSourceDialogFragment.setArguments(bundle);
        photoSourceDialogFragment.show(getParentFragmentManager(), "PhotoSourceDialogFragment");
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getContext();
        if (context == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("ujet_smart_action_type", "");
            Intrinsics.checkNotNullExpressionValue(string, "it.getString(SMART_ACTION_TYPE, \"\")");
            this.t = string;
        }
        this.o = new PhotoSelectedPresenter(UjetInternal.getCurrentUploadRepository(context), this);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_selected_photo;
        dialogBuilderImpl.e = dialogBuilderImpl.m.getResources().getString(R.string.ujet_photo_title);
        dialogBuilderImpl.g = 17;
        Dialog dialogA = BaseDialogeBuilderExtensionsKt.a(dialogBuilderImpl.a(false), getContext()).a();
        Context context = getContext();
        if (context == null) {
            return dialogA;
        }
        FancyButton fancyButton = (FancyButton) dialogA.findViewById(R.id.send);
        this.q = fancyButton;
        UjetStyle ujetStyleO = O();
        if (fancyButton != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO, fancyButton);
        }
        FancyButton fancyButton2 = (FancyButton) dialogA.findViewById(R.id.add_more);
        this.r = fancyButton2;
        UjetStyle ujetStyleO2 = O();
        if (fancyButton2 != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO2, fancyButton2);
        }
        FancyButton fancyButton3 = this.r;
        if (fancyButton3 != null) {
            fancyButton3.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.photo.selected.PhotoSelectedDialogFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhotoSelectedDialogFragment.c(this.f$0, view);
                }
            });
        }
        GridView gridView = (GridView) dialogA.findViewById(R.id.grid_view);
        ImageAdapter imageAdapter = new ImageAdapter(this, context);
        this.s = imageAdapter;
        gridView.setAdapter((ListAdapter) imageAdapter);
        if (Degrees.a(Degrees.a(context))) {
            gridView.setNumColumns(4);
            gridView.setHorizontalSpacing(0);
        }
        this.p = gridView;
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.p = null;
        this.q = null;
        this.r = null;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        PhotoSelectedPresenter photoSelectedPresenter = this.o;
        if (photoSelectedPresenter != null) {
            photoSelectedPresenter.d();
        }
    }

    public static final void a(PhotoSelectedDialogFragment photoSelectedDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(photoSelectedDialogFragment, "this$0");
        PhotoSelectedPresenter photoSelectedPresenter = photoSelectedDialogFragment.o;
        if (photoSelectedPresenter != null) {
            if (photoSelectedPresenter.b().size() == 0) {
                Logger.b("No photo to send", new Object[0]);
                return;
            }
            UploadRepository uploadRepository = photoSelectedPresenter.a;
            if (uploadRepository != null) {
                MediaFile.Status status = MediaFile.Status.Selected;
                MediaFile.Status status2 = MediaFile.Status.Pending;
                MediaFile.Type type = MediaFile.Type.Photo;
                Intrinsics.checkNotNullParameter(status, "fromStatus");
                Intrinsics.checkNotNullParameter(type, "mediaType");
                uploadRepository.c();
                for (Object obj : uploadRepository.f) {
                    Intrinsics.checkNotNullExpressionValue(obj, "mediaFiles");
                    MediaFile mediaFile = (MediaFile) obj;
                    if (mediaFile.getType() == type && mediaFile.getStatus() == status) {
                        mediaFile.setStatus(status2);
                    }
                }
                uploadRepository.d();
            }
            Lazy lazy = SmartActionManager.a;
            SmartActionResultsDelegate.a(MediaFile.Type.Photo, false, (PsaPresenter) SmartActionManager.f);
            BottomSheetUtil.Companion.a();
            photoSelectedPresenter.a();
        }
    }
}
