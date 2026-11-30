package com.disney.wdpro.mstemplate.ui.media;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.common.util.UnstableApi;
import androidx.recyclerview.widget.GridLayoutManager;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.base.BaseFragment;
import com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter;
import com.disney.wdpro.mstemplate.base.FooterSpaceAdapter;
import com.disney.wdpro.mstemplate.bean.MediaData;
import com.disney.wdpro.mstemplate.common.Constant;
import com.disney.wdpro.mstemplate.databinding.FragmentTemplateMediaBinding;
import com.disney.wdpro.mstemplate.dialog.ToastDialog;
import com.disney.wdpro.mstemplate.engine.util.WhiteList;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002./B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0016J\b\u0010 \u001a\u00020\u001cH\u0002J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#J\u0016\u0010!\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&J\u0010\u0010'\u001a\u00020\u00142\b\u0010(\u001a\u0004\u0018\u00010#J\u0018\u0010)\u001a\u00020\u001c2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+H\u0016J\u0010\u0010-\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u0014H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u0018\u0010\u0019¨\u00060"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/media/MediaFragment;", "Lcom/disney/wdpro/mstemplate/base/BaseFragment;", "Lcom/disney/wdpro/mstemplate/databinding/FragmentTemplateMediaBinding;", "Lcom/disney/wdpro/mstemplate/ui/media/MediaListener;", "listener", "Lcom/disney/wdpro/mstemplate/ui/media/MediaFragment$MediaChangeListener;", "<init>", "(Lcom/disney/wdpro/mstemplate/ui/media/MediaFragment$MediaChangeListener;)V", "mAdapter", "Lcom/disney/wdpro/mstemplate/ui/media/MediaSelectAdapter;", "getMAdapter", "()Lcom/disney/wdpro/mstemplate/ui/media/MediaSelectAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "footerAdapter", "Lcom/disney/wdpro/mstemplate/base/FooterSpaceAdapter;", "getFooterAdapter", "()Lcom/disney/wdpro/mstemplate/base/FooterSpaceAdapter;", "footerAdapter$delegate", "SPAN_COUNT", "", "mType", "viewModel", "Lcom/disney/wdpro/mstemplate/ui/media/MediaModel;", "getViewModel", "()Lcom/disney/wdpro/mstemplate/ui/media/MediaModel;", "viewModel$delegate", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "initListener", "dealSelectedState", "path", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "mediaChange", "", "dealSelected", "mediaPath", "onMediaBack", "mediaData", "", "Lcom/disney/wdpro/mstemplate/bean/MediaData;", "onItemChange", "MediaChangeListener", "Companion", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@UnstableApi
public final class MediaFragment extends BaseFragment<FragmentTemplateMediaBinding> implements MediaListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int SPAN_COUNT;

    /* JADX INFO: renamed from: footerAdapter$delegate, reason: from kotlin metadata */
    private final Lazy footerAdapter;
    private final MediaChangeListener listener;

    /* JADX INFO: renamed from: mAdapter$delegate, reason: from kotlin metadata */
    private final Lazy mAdapter;
    private int mType;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/media/MediaFragment$Companion;", "", "<init>", "()V", "create", "Lcom/disney/wdpro/mstemplate/ui/media/MediaFragment;", "type", "", "listener", "Lcom/disney/wdpro/mstemplate/ui/media/MediaFragment$MediaChangeListener;", "selectType", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MediaFragment create(int type, MediaChangeListener listener, int selectType) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            MediaFragment mediaFragment = new MediaFragment(listener);
            Bundle bundle = new Bundle();
            bundle.putInt(Constant.MEDIA_TYPE, type);
            bundle.putInt(Constant.SELECTED_TYPE, selectType);
            mediaFragment.setArguments(bundle);
            return mediaFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/media/MediaFragment$MediaChangeListener;", "", "onMediaChange", "", "mediaData", "Lcom/disney/wdpro/mstemplate/bean/MediaData;", "onOneFinishMediaChange", "", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface MediaChangeListener {
        boolean onMediaChange(MediaData mediaData);

        void onOneFinishMediaChange(MediaData mediaData);
    }

    public MediaFragment(MediaChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        this.mAdapter = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mstemplate.ui.media.MediaFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return MediaFragment.mAdapter_delegate$lambda$0();
            }
        });
        this.footerAdapter = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mstemplate.ui.media.MediaFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return MediaFragment.footerAdapter_delegate$lambda$1();
            }
        });
        this.SPAN_COUNT = 3;
        final Function0 function0 = new Function0() { // from class: com.disney.wdpro.mstemplate.ui.media.MediaFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Fragment mo3339invoke() {
                return this;
            }
        };
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(MediaModel.class), new Function0() { // from class: com.disney.wdpro.mstemplate.ui.media.MediaFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final ViewModelStore mo3339invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function0.mo3339invoke()).getViewModelStore();
                Intrinsics.checkExpressionValueIsNotNull(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, null);
    }

    public static final MediaFragment create(int i, MediaChangeListener mediaChangeListener, int i2) {
        return INSTANCE.create(i, mediaChangeListener, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FooterSpaceAdapter footerAdapter_delegate$lambda$1() {
        return new FooterSpaceAdapter();
    }

    private final FooterSpaceAdapter getFooterAdapter() {
        return (FooterSpaceAdapter) this.footerAdapter.getValue();
    }

    private final MediaSelectAdapter getMAdapter() {
        return (MediaSelectAdapter) this.mAdapter.getValue();
    }

    private final MediaModel getViewModel() {
        return (MediaModel) this.viewModel.getValue();
    }

    private final void initListener() {
        getMAdapter().setOnItemClick(new Function2() { // from class: com.disney.wdpro.mstemplate.ui.media.MediaFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MediaFragment.initListener$lambda$3(this.f$0, (MediaData) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$3(MediaFragment mediaFragment, MediaData item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        mediaFragment.dealSelectedState(i, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaSelectAdapter mAdapter_delegate$lambda$0() {
        return new MediaSelectAdapter();
    }

    public final int dealSelected(String mediaPath) {
        if (mediaPath != null && (!StringsKt.isBlank(mediaPath))) {
            if (this.mType == 1) {
                boolean z = false;
                int i = 0;
                for (Object obj : getMAdapter().getItems()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    MediaData mediaData = (MediaData) obj;
                    if (mediaData.getSelectClipCount() != 0) {
                        mediaData.setSelectClipCount(0);
                        getMAdapter().notifyItemChanged(i);
                        if (Intrinsics.areEqual(mediaData.getPath(), mediaPath)) {
                            z = true;
                        }
                    }
                    i = i2;
                }
                if (z) {
                    return -1;
                }
            }
            int size = getMAdapter().getItems().size();
            for (int i3 = 0; i3 < size; i3++) {
                MediaData item = getMAdapter().getItem(i3);
                if (item != null && Intrinsics.areEqual(mediaPath, item.getThumbPath())) {
                    item.setSelectClipCount(item.getSelectClipCount() + 1);
                    MediaModel.dealSelected$default(getViewModel(), item, i3, false, 4, null);
                    return i3;
                }
            }
        }
        return -1;
    }

    public final void dealSelectedState(int position, boolean mediaChange) {
        MediaData item = getMAdapter().getItem(position);
        if (item == null) {
            return;
        }
        if (!WhiteList.INSTANCE.isInTimelineWhiteList(item.getPath())) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            String string = getString(R.string.error_clip_file_is_invalid);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            new ToastDialog(contextRequireContext, 0, string, 0, 0L, 26, null).show();
            return;
        }
        if (this.mType == 1) {
            this.listener.onOneFinishMediaChange(item);
            return;
        }
        if (mediaChange && item.getSelectClipCount() > 0) {
            this.listener.onMediaChange(item);
            return;
        }
        if (mediaChange && this.listener.onMediaChange(item)) {
            MediaModel.dealSelected$default(getViewModel(), item, position, false, 4, null);
        } else {
            if (mediaChange) {
                return;
            }
            MediaModel.dealSelected$default(getViewModel(), item, position, false, 4, null);
        }
    }

    public final void dealSelectedState(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        int i = -1;
        int i2 = 0;
        for (Object obj : getMAdapter().getItems()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MediaData mediaData = (MediaData) obj;
            if (Intrinsics.areEqual(mediaData.getPath(), path)) {
                mediaData.setSelectClipCount(mediaData.getSelectClipCount() - 1);
                mediaData.setSelectClipCount(mediaData.getSelectClipCount() < 0 ? 0 : mediaData.getSelectClipCount());
                i = i2;
            }
            i2 = i3;
        }
        if (i == -1) {
            return;
        }
        getMAdapter().notifyItemChanged(i);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mType = arguments.getInt(Constant.SELECTED_TYPE);
            getViewModel().getMediaList(arguments.getInt(Constant.MEDIA_TYPE));
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseFragment
    public void initView(Bundle savedInstanceState) {
        super.initView(savedInstanceState);
        getViewModel().setListener(this);
        getMBinding().recyclerView.setLayoutManager(new GridLayoutManager(getContext(), this.SPAN_COUNT));
        getMAdapter().setFooterAdapter(getFooterAdapter());
        getMBinding().recyclerView.setAdapter(getMAdapter().asConcatAdapter());
        initListener();
    }

    @Override // com.disney.wdpro.mstemplate.ui.media.MediaListener
    public void onItemChange(int position) {
        getMAdapter().notifyItemChanged(position);
    }

    @Override // com.disney.wdpro.mstemplate.ui.media.MediaListener
    public void onMediaBack(List<MediaData> mediaData) {
        if (mediaData != null && (!mediaData.isEmpty())) {
            BaseViewBindingAdapter.updateItemsDiff$default(getMAdapter(), new ArrayList(), null, null, 6, null);
            getFooterAdapter().clearItems();
        }
        if (mediaData != null) {
            BaseViewBindingAdapter.updateItemsDiff$default(getMAdapter(), mediaData, null, null, 6, null);
            getFooterAdapter().initialize();
        }
        if (getMAdapter().getItems().isEmpty()) {
            return;
        }
        getMBinding().recyclerView.setVisibility(0);
    }
}
