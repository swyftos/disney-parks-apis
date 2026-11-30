package com.disney.wdpro.mstemplate.ui.media;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.media3.common.util.UnstableApi;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.bumptech.glide.Glide;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.base.BaseActivity;
import com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter;
import com.disney.wdpro.mstemplate.bean.MediaData;
import com.disney.wdpro.mstemplate.bean.Template;
import com.disney.wdpro.mstemplate.bean.TemplateClip;
import com.disney.wdpro.mstemplate.common.Constant;
import com.disney.wdpro.mstemplate.databinding.ActivityTemplateMaterialBinding;
import com.disney.wdpro.mstemplate.decoration.LeftHorizontalItemDecoration;
import com.disney.wdpro.mstemplate.dialog.ConvertProgressDialog;
import com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog;
import com.disney.wdpro.mstemplate.dialog.ToastDialog;
import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.engine.EditorEngine;
import com.disney.wdpro.mstemplate.engine.util.ConvertFileManager;
import com.disney.wdpro.mstemplate.engine.util.IConvertManager;
import com.disney.wdpro.mstemplate.engine.util.WhiteList;
import com.disney.wdpro.mstemplate.manager.AppConfigManager;
import com.disney.wdpro.mstemplate.manager.TemplateClipListStore;
import com.disney.wdpro.mstemplate.manager.VideoTemplateContext;
import com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.mstemplate.utils.IntentExtKt;
import com.disney.wdpro.mstemplate.view.DynamicSizingTextView;
import com.disney.wdpro.support.acp.ACPUtils;
import com.fort.andjni.JniLib0;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 L2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0014J\u0012\u0010%\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0012\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\"H\u0016J\b\u0010+\u001a\u00020\"H\u0016J\b\u0010,\u001a\u00020\"H\u0016J\u0016\u0010-\u001a\u00020\"2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J \u0010/\u001a\u00020\"2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0002J\u0016\u00106\u001a\u00020\"2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0006\u00107\u001a\u00020\"J\u0010\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020\u0010H\u0002J\u001a\u0010:\u001a\u00020\"2\u0006\u00109\u001a\u00020\u00102\b\u0010;\u001a\u0004\u0018\u00010<H\u0002J\u0010\u0010=\u001a\u00020\"2\u0006\u0010>\u001a\u00020\fH\u0002J\b\u0010=\u001a\u00020\"H\u0002J\u0010\u0010?\u001a\u00020\"2\u0006\u0010@\u001a\u00020AH\u0002J\u0010\u0010B\u001a\u00020\"2\u0006\u0010C\u001a\u00020DH\u0002J\u0012\u0010E\u001a\u00020\"2\b\u0010F\u001a\u0004\u0018\u00010\u0013H\u0002J\u0016\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020\u00132\u0006\u0010@\u001a\u00020AJ\b\u0010K\u001a\u00020\"H\u0014R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010G\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/media/MaterialSelectActivity;", "Lcom/disney/wdpro/mstemplate/base/BaseActivity;", "Lcom/disney/wdpro/mstemplate/databinding/ActivityTemplateMaterialBinding;", "<init>", "()V", "mSelectedAdapter", "Lcom/disney/wdpro/mstemplate/ui/media/MediaSelectedAdapter;", "getMSelectedAdapter", "()Lcom/disney/wdpro/mstemplate/ui/media/MediaSelectedAdapter;", "mSelectedAdapter$delegate", "Lkotlin/Lazy;", "mTemplateId", "", "mTemplate", "Lcom/disney/wdpro/mstemplate/bean/Template;", "mType", "", "mClipList", "", "Lcom/disney/wdpro/mstemplate/bean/TemplateClip;", "mFragmentList", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/mstemplate/ui/media/MediaFragment;", "Lkotlin/collections/ArrayList;", "originalTypefaces", "", "Landroid/graphics/Typeface;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "getTabTextView", "Landroid/widget/TextView;", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "initView", "backPressed", "initListener", "goConvertOrNext", FinderAnalyticsConstants.MAIN_MAP_LIST_SCREEN_TYPE, "convert", "context", "Landroid/content/Context;", "convertParam", "Lcom/disney/wdpro/mstemplate/engine/util/IConvertManager$ConvertParam;", "listener", "Lcom/disney/wdpro/mstemplate/engine/util/ConvertFileManager$EventListener;", "goNext", "showSelectRatioView", "toCutSameEditor", "tag", "goEditPage", "timeline", "Lcom/meicam/sdk/NvsTimeline;", "dealMediaUnselected", "path", "dealMediaSelect", "mediaData", "Lcom/disney/wdpro/mstemplate/bean/MediaData;", "dealNextDisplay", "enable", "", "dealFinishResult", "clip", "mMediaListener", "Lcom/disney/wdpro/mstemplate/ui/media/MediaFragment$MediaChangeListener;", "setMediaSelected", "templateClip", "onDestroy", "Companion", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@UnstableApi
public final class MaterialSelectActivity extends BaseActivity<ActivityTemplateMaterialBinding> {
    public static final int TYPE_DEFAULT = 0;
    public static final int TYPE_ONE_FINISH = 1;

    @Inject
    public ACPUtils acpUtils;
    private List<TemplateClip> mClipList;
    private Template mTemplate;
    private String mTemplateId;
    private int mType;

    /* JADX INFO: renamed from: mSelectedAdapter$delegate, reason: from kotlin metadata */
    private final Lazy mSelectedAdapter = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return MaterialSelectActivity.mSelectedAdapter_delegate$lambda$0();
        }
    });
    private ArrayList<MediaFragment> mFragmentList = new ArrayList<>(3);
    private final Map<Integer, Typeface> originalTypefaces = new LinkedHashMap();
    private final MediaFragment.MediaChangeListener mMediaListener = new MediaFragment.MediaChangeListener() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity$mMediaListener$1
        /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context, com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity] */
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
        @Override // com.disney.wdpro.mstemplate.ui.media.MediaFragment.MediaChangeListener
        public boolean onMediaChange(MediaData mediaData) {
            String filePath;
            Intrinsics.checkNotNullParameter(mediaData, "mediaData");
            MediaSelectedAdapter mSelectedAdapter = this.this$0.getMSelectedAdapter();
            ?? r2 = this.this$0;
            TemplateClip item = mSelectedAdapter.getItem(mSelectedAdapter.getSelectedPosition());
            if (item == null) {
                return false;
            }
            NvsAVFileInfo fileInfo = EditorController.INSTANCE.getFileInfo(mediaData.getPath());
            if (fileInfo == null) {
                String string = r2.getString(R.string.content_too_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                new ToastDialog(r2, 0, string, 0, 0L, 26, null).show();
                return false;
            }
            long duration = fileInfo.getDuration();
            if (item.getType() == 1 || item.getType() == 4) {
                if (mediaData.getType() == 1 && item.getTrimDuration() > duration) {
                    String videoTemplateErrorTooShortText = r2.getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateErrorTooShortText();
                    Intrinsics.checkNotNull(videoTemplateErrorTooShortText);
                    new ToastDialog(r2, 0, videoTemplateErrorTooShortText, 0, 0L, 26, null).show();
                    return false;
                }
                if (mediaData.getType() == 2) {
                    String string2 = r2.getString(R.string.clip_need_video);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    new ToastDialog(r2, 0, string2, 0, 0L, 26, null).show();
                    return false;
                }
            } else {
                if (item.getType() != 2) {
                    if (item.getType() == 0) {
                        if (mediaData.getType() == 1 && item.getTrimDuration() > duration) {
                            String videoTemplateErrorTooShortText2 = r2.getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateErrorTooShortText();
                            Intrinsics.checkNotNull(videoTemplateErrorTooShortText2);
                            new ToastDialog(r2, 0, videoTemplateErrorTooShortText2, 0, 0L, 26, null).show();
                        }
                    }
                    return false;
                }
                if (mediaData.getType() == 1 && !mediaData.getIsGif()) {
                    String string3 = r2.getString(R.string.clip_need_photo);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    new ToastDialog(r2, 0, string3, 0, 0L, 26, null).show();
                    return false;
                }
            }
            if (((MaterialSelectActivity) r2).mType == 0 || ((MaterialSelectActivity) r2).mType == 1) {
                if (mediaData.getType() != 2) {
                    int size = mSelectedAdapter.getItems().size();
                    long jMax = 0;
                    for (int i = 0; i < size; i++) {
                        TemplateClip templateClip = mSelectedAdapter.getItems().get(i);
                        if (Intrinsics.areEqual(templateClip.getFootageId(), item.getFootageId())) {
                            jMax = Math.max(jMax, templateClip.getTrimDuration());
                        }
                    }
                    if (jMax > duration) {
                        String videoTemplateErrorTooShortText3 = r2.getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateErrorTooShortText();
                        Intrinsics.checkNotNull(videoTemplateErrorTooShortText3);
                        new ToastDialog(r2, 0, videoTemplateErrorTooShortText3, 0, 0L, 26, null).show();
                        return true;
                    }
                }
                int size2 = mSelectedAdapter.getItems().size();
                for (int i2 = 0; i2 < size2; i2++) {
                    TemplateClip templateClip2 = mSelectedAdapter.getItems().get(i2);
                    if (Intrinsics.areEqual(templateClip2.getFootageId(), item.getFootageId()) && ((filePath = templateClip2.getFilePath()) == null || StringsKt.isBlank(filePath))) {
                        r2.setMediaSelected(templateClip2, mediaData);
                    }
                }
            }
            return true;
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [android.content.Context, com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity] */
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
        @Override // com.disney.wdpro.mstemplate.ui.media.MediaFragment.MediaChangeListener
        public void onOneFinishMediaChange(MediaData mediaData) {
            Intrinsics.checkNotNullParameter(mediaData, "mediaData");
            if (this.this$0.mType != 1 || this.this$0.getMSelectedAdapter().getItems().isEmpty()) {
                return;
            }
            TemplateClip templateClip = this.this$0.getMSelectedAdapter().getItems().get(0);
            if (Intrinsics.areEqual(templateClip.getFilePath(), mediaData.getPath())) {
                this.this$0.getMSelectedAdapter().deleteClip(0);
                this.this$0.dealMediaSelect(mediaData);
                this.this$0.dealNextDisplay(false);
                return;
            }
            templateClip.setMediaType(mediaData.getType());
            MediaSelectedAdapter mSelectedAdapter = this.this$0.getMSelectedAdapter();
            ?? r4 = this.this$0;
            if (((MaterialSelectActivity) r4).mType == 1) {
                mSelectedAdapter.setSelectedPosition(0);
            }
            TemplateClip item = mSelectedAdapter.getItem(mSelectedAdapter.getSelectedPosition());
            if (item == null) {
                return;
            }
            NvsAVFileInfo fileInfo = EditorController.INSTANCE.getFileInfo(mediaData.getPath());
            if (fileInfo == null) {
                String string = r4.getString(R.string.content_too_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                new ToastDialog(r4, 0, string, 0, 0L, 26, null).show();
                return;
            }
            long duration = fileInfo.getDuration();
            if (item.getType() == 1 || item.getType() == 4) {
                if (mediaData.getType() == 1 && item.getTrimDuration() > duration) {
                    String videoTemplateErrorTooShortText = r4.getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateErrorTooShortText();
                    Intrinsics.checkNotNull(videoTemplateErrorTooShortText);
                    new ToastDialog(r4, 0, videoTemplateErrorTooShortText, 0, 0L, 26, null).show();
                    return;
                } else if (mediaData.getType() == 2) {
                    String string2 = r4.getString(R.string.clip_need_video);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    new ToastDialog(r4, 0, string2, 0, 0L, 26, null).show();
                    return;
                }
            } else if (item.getType() != 2) {
                if (item.getType() != 0) {
                    return;
                }
                if (mediaData.getType() == 1 && item.getTrimDuration() > duration) {
                    String videoTemplateErrorTooShortText2 = r4.getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateErrorTooShortText();
                    Intrinsics.checkNotNull(videoTemplateErrorTooShortText2);
                    new ToastDialog(r4, 0, videoTemplateErrorTooShortText2, 0, 0L, 26, null).show();
                    return;
                }
            } else if (mediaData.getType() == 1 && !mediaData.getIsGif()) {
                String string3 = r4.getString(R.string.clip_need_photo);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                new ToastDialog(r4, 0, string3, 0, 0L, 26, null).show();
                return;
            }
            if (((MaterialSelectActivity) r4).mType == 0 || ((MaterialSelectActivity) r4).mType == 1) {
                if (mediaData.getType() != 2) {
                    int size = mSelectedAdapter.getItems().size();
                    long jMax = 0;
                    for (int i = 0; i < size; i++) {
                        TemplateClip templateClip2 = mSelectedAdapter.getItems().get(i);
                        if (Intrinsics.areEqual(templateClip2.getFootageId(), item.getFootageId())) {
                            jMax = Math.max(jMax, templateClip2.getTrimDuration());
                        }
                    }
                    if (jMax > duration) {
                        String videoTemplateErrorTooShortText3 = r4.getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateErrorTooShortText();
                        Intrinsics.checkNotNull(videoTemplateErrorTooShortText3);
                        new ToastDialog(r4, 0, videoTemplateErrorTooShortText3, 0, 0L, 26, null).show();
                        return;
                    }
                }
                int size2 = mSelectedAdapter.getItems().size();
                for (int i2 = 0; i2 < size2; i2++) {
                    TemplateClip templateClip3 = mSelectedAdapter.getItems().get(i2);
                    if (Intrinsics.areEqual(templateClip3.getFootageId(), item.getFootageId())) {
                        String filePath = templateClip3.getFilePath();
                        if (filePath == null || StringsKt.isBlank(filePath)) {
                            r4.setMediaSelected(templateClip3, mediaData);
                        } else if (((MaterialSelectActivity) r4).mType == 1) {
                            r4.dealMediaSelect(mediaData);
                        }
                    }
                }
                mSelectedAdapter.setSelected(mediaData);
                if (mSelectedAdapter.getSelectedPosition() != -1) {
                    r4.getMBinding().recyclerView.scrollToPosition(mSelectedAdapter.getSelectedPosition());
                } else {
                    r4.dealNextDisplay(true);
                    r4.getMBinding().recyclerView.scrollToPosition(mSelectedAdapter.getItems().size() - 1);
                }
            }
        }
    };

    private final void convert(Context context, IConvertManager.ConvertParam convertParam, ConvertFileManager.EventListener listener) {
        new ConvertProgressDialog(context, 0, convertParam, listener, 2, null).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void dealFinishResult(TemplateClip clip) {
        Intent intent = new Intent();
        intent.putExtra(Constant.TEMPLATE_CLIP, clip);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dealMediaSelect(MediaData mediaData) {
        if (mediaData.getType() == 0) {
            this.mFragmentList.get(0).dealSelected(mediaData.getThumbPath());
            this.mFragmentList.get(1).dealSelected(mediaData.getThumbPath());
            this.mFragmentList.get(2).dealSelected(mediaData.getThumbPath());
        } else if (2 == mediaData.getType()) {
            this.mFragmentList.get(2).dealSelected(mediaData.getThumbPath());
            this.mFragmentList.get(0).dealSelected(mediaData.getThumbPath());
        } else {
            this.mFragmentList.get(1).dealSelected(mediaData.getThumbPath());
            this.mFragmentList.get(0).dealSelected(mediaData.getThumbPath());
        }
    }

    private final void dealMediaUnselected() {
        int size = this.mFragmentList.size();
        for (int i = 0; i < size; i++) {
            MediaFragment mediaFragment = this.mFragmentList.get(i);
            Intrinsics.checkNotNullExpressionValue(mediaFragment, "get(...)");
            mediaFragment.dealSelectedState(i, false);
        }
        dealNextDisplay(false);
    }

    private final void dealMediaUnselected(String path) {
        int size = this.mFragmentList.size();
        for (int i = 0; i < size; i++) {
            MediaFragment mediaFragment = this.mFragmentList.get(i);
            Intrinsics.checkNotNullExpressionValue(mediaFragment, "get(...)");
            mediaFragment.dealSelectedState(path);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dealNextDisplay(boolean enable) {
        DynamicSizingTextView dynamicSizingTextView = getMBinding().textNext;
        if (dynamicSizingTextView.isEnabled() == enable) {
            return;
        }
        if (enable) {
            dynamicSizingTextView.setBackgroundResource(R.drawable.bg_rectangle_round_select_next);
            dynamicSizingTextView.setTextColor(dynamicSizingTextView.getResources().getColor(R.color.color_0C0D25, null));
        } else {
            dynamicSizingTextView.setBackgroundResource(R.drawable.bg_rectangle_round_next);
            dynamicSizingTextView.setTextColor(dynamicSizingTextView.getResources().getColor(R.color.white, null));
        }
        dynamicSizingTextView.setEnabled(enable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaSelectedAdapter getMSelectedAdapter() {
        return (MediaSelectedAdapter) this.mSelectedAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getTabTextView(TabLayout.Tab tab) {
        TabLayout.TabView view = tab.view;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        int childCount = view.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = view.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                return textView;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void goConvertOrNext(final List<TemplateClip> list) {
        IConvertManager.ConvertParam convertParam = new IConvertManager.ConvertParam();
        Iterator<TemplateClip> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            String filePath = it.next().getFilePath();
            if (WhiteList.isCovert4KFileWhiteList(filePath)) {
                convertParam.appendParam(filePath, "");
                z = true;
            }
        }
        if (z) {
            convert(this, convertParam, new ConvertFileManager.EventListener() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity.goConvertOrNext.1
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
                @Override // com.disney.wdpro.mstemplate.engine.util.ConvertFileManager.EventListener
                public void onConvertFinish(IConvertManager.ConvertParam convertParam2, boolean convertSuccess) {
                    if (!convertSuccess) {
                        ComponentActivity componentActivity = this;
                        String string = componentActivity.getString(R.string.convert_failed);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        new ToastDialog(componentActivity, 0, string, 0, 0L, 26, null).show();
                        return;
                    }
                    if (convertParam2 != null) {
                        Map<String, IConvertManager.ConvertParam.Param> map = convertParam2.paramMap;
                        for (TemplateClip templateClip : list) {
                            IConvertManager.ConvertParam.Param param = map.get(templateClip.getFilePath());
                            if (param != null) {
                                templateClip.setFilePath(param.dstFile);
                            }
                        }
                    }
                    this.goNext(list);
                }
            });
        } else {
            goNext(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void goEditPage(int tag, NvsTimeline timeline) {
        EditorEngine editorEngine = EditorEngine.INSTANCE;
        editorEngine.setCurrentTimeline(editorEngine.recoverFromCloudDraft(timeline));
        Intent intent = new Intent((Context) this, (Class<?>) CutSameEditorActivity.class);
        List<TemplateClip> items = getMSelectedAdapter().getItems();
        Intrinsics.checkNotNull(items, "null cannot be cast to non-null type java.util.ArrayList<out android.os.Parcelable?>");
        intent.putParcelableArrayListExtra(Constant.TEMPLATE_CLIP_LIST, (ArrayList) items);
        intent.putExtra(Constant.TEMPLATE_ID, this.mTemplateId);
        intent.putExtra(Constant.TEMPLATE_RATIO, tag);
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goNext(List<TemplateClip> list) {
        if (this.mType == 1) {
            dealFinishResult(list.get(0));
        } else {
            showSelectRatioView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$10(MaterialSelectActivity materialSelectActivity, AppCompatImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        materialSelectActivity.backPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$11(ConstraintLayout it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$13(MaterialSelectActivity materialSelectActivity, DynamicSizingTextView it) {
        Object next;
        Intrinsics.checkNotNullParameter(it, "it");
        List<TemplateClip> items = materialSelectActivity.getMSelectedAdapter().getItems();
        if (!items.isEmpty()) {
            if (materialSelectActivity.mType == 1) {
                Iterator<T> it2 = TemplateClipListStore.INSTANCE.getAll().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    TemplateClip templateClip = (TemplateClip) next;
                    if (templateClip.getTrackIndex() == items.get(0).getTrackIndex() && templateClip.getInPoint() == items.get(0).getInPoint() && Intrinsics.areEqual(templateClip.getClipIndexInTimelineList(), items.get(0).getClipIndexInTimelineList()) && Intrinsics.areEqual(templateClip.getClipTrackIndexInTimelineList(), items.get(0).getClipTrackIndexInTimelineList())) {
                        break;
                    }
                }
                TemplateClip templateClip2 = (TemplateClip) next;
                if (templateClip2 != null) {
                    templateClip2.update(items.get(0));
                }
            } else {
                TemplateClipListStore templateClipListStore = TemplateClipListStore.INSTANCE;
                templateClipListStore.clear();
                templateClipListStore.init(items);
            }
        }
        if (AppConfigManager.INSTANCE.needConvert()) {
            materialSelectActivity.goConvertOrNext(items);
        } else {
            materialSelectActivity.goNext(items);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initListener$lambda$14(MaterialSelectActivity materialSelectActivity, TemplateClip item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        String filePath = item.getFilePath();
        if (filePath == null || StringsKt.isBlank(filePath)) {
            return Unit.INSTANCE;
        }
        IntentExtKt.startMediaPreview(materialSelectActivity, item.getFilePath(), item.getMediaType());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$18(MaterialSelectActivity materialSelectActivity, TemplateClip item, int i) {
        String filePath;
        Intrinsics.checkNotNullParameter(item, "item");
        if (materialSelectActivity.mType == 1 && !materialSelectActivity.getMSelectedAdapter().getItems().isEmpty()) {
            MediaData thumbPath = new MediaData().setType(item.getType()).setThumbPath(item.getFilePath());
            Intrinsics.checkNotNullExpressionValue(thumbPath, "setThumbPath(...)");
            materialSelectActivity.dealMediaSelect(thumbPath);
            materialSelectActivity.getMSelectedAdapter().deleteClip(0);
            materialSelectActivity.dealNextDisplay(false);
            return Unit.INSTANCE;
        }
        MediaSelectedAdapter mSelectedAdapter = materialSelectActivity.getMSelectedAdapter();
        TemplateClip item2 = mSelectedAdapter.getItem(i);
        if (item2 != null) {
            String filePath2 = item2.getFilePath();
            int size = mSelectedAdapter.getItems().size();
            for (int i2 = 0; i2 < size; i2++) {
                TemplateClip item3 = mSelectedAdapter.getItem(i2);
                if (item3 != null) {
                    if (Intrinsics.areEqual(item2.getFootageId(), item3.getFootageId()) && (filePath = item3.getFilePath()) != null) {
                        if (StringsKt.isBlank(filePath)) {
                            filePath = null;
                        }
                        if (filePath != null) {
                            materialSelectActivity.dealMediaUnselected(filePath);
                            mSelectedAdapter.deleteClip(i2);
                        }
                    }
                }
            }
            if (!mSelectedAdapter.hasSameMedia(filePath2)) {
                materialSelectActivity.dealMediaUnselected();
            }
            if (mSelectedAdapter.getSelectedPosition() >= 0) {
                materialSelectActivity.getMBinding().recyclerView.scrollToPosition(mSelectedAdapter.getSelectedPosition());
                materialSelectActivity.dealNextDisplay(false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$4(ArrayList arrayList, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        tab.setText((CharSequence) arrayList.get(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$6(ActivityTemplateMaterialBinding activityTemplateMaterialBinding, MaterialSelectActivity materialSelectActivity) {
        TabLayout.Tab tabAt;
        TextView tabTextView;
        TextView tabTextView2;
        int tabCount = activityTemplateMaterialBinding.tabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.Tab tabAt2 = activityTemplateMaterialBinding.tabLayout.getTabAt(i);
            if (tabAt2 != null && (tabTextView2 = materialSelectActivity.getTabTextView(tabAt2)) != null) {
                materialSelectActivity.originalTypefaces.put(Integer.valueOf(i), tabTextView2.getTypeface());
            }
        }
        int selectedTabPosition = activityTemplateMaterialBinding.tabLayout.getSelectedTabPosition();
        if (selectedTabPosition < 0 || (tabAt = activityTemplateMaterialBinding.tabLayout.getTabAt(selectedTabPosition)) == null || (tabTextView = materialSelectActivity.getTabTextView(tabAt)) == null) {
            return;
        }
        tabTextView.setTypeface(Typeface.create(materialSelectActivity.originalTypefaces.get(Integer.valueOf(selectedTabPosition)), 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaSelectedAdapter mSelectedAdapter_delegate$lambda$0() {
        return new MediaSelectedAdapter();
    }

    private final void toCutSameEditor(int tag) {
        EditorController.INSTANCE.changeTemplateAspectRatio(this.mTemplateId, tag);
        ArrayList arrayList = new ArrayList();
        for (TemplateClip templateClip : getMSelectedAdapter().getItems()) {
            NvsStreamingContext.templateFootageInfo templatefootageinfo = new NvsStreamingContext.templateFootageInfo();
            templatefootageinfo.footageId = templateClip.getFootageId();
            templatefootageinfo.reverseFilePath = templateClip.getReversePath();
            templatefootageinfo.filePath = templateClip.getFilePath();
            arrayList.add(templatefootageinfo);
        }
        NvsTimeline nvsTimelineCreateTimeline = NvsStreamingContext.getInstance().createTimeline(this.mTemplateId, arrayList, 0);
        if (nvsTimelineCreateTimeline != null) {
            goEditPage(tag, nvsTimelineCreateTimeline);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void backPressed() {
        List<TemplateClip> items = getMSelectedAdapter().getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            String filePath = ((TemplateClip) obj).getFilePath();
            if (filePath != null && (!StringsKt.isBlank(filePath))) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            finish();
            return;
        }
        new PrivacyPolicyDialog(this, 0, 2, new PrivacyPolicyDialog.OnPrivacyClickListener() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity.backPressed.1
            @Override // com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog.OnPrivacyClickListener
            public void onButtonClick(boolean isAgree) {
                if (isAgree) {
                    return;
                }
                MaterialSelectActivity.this.finish();
            }

            @Override // com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog.OnPrivacyClickListener
            public void pageJumpToWeb(String clickTextContent) {
                Intrinsics.checkNotNullParameter(clickTextContent, "clickTextContent");
            }
        }, 2, null).show();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initData(Bundle savedInstanceState) {
        TemplateClip templateClip;
        Intent intent = getIntent();
        if (intent != null) {
            this.mTemplate = (Template) intent.getParcelableExtra("template");
            Bundle extras = intent.getExtras();
            if (extras != null) {
                int i = extras.getInt(Constant.SELECTED_TYPE, 0);
                this.mType = i;
                if (i == 0) {
                    this.mClipList = intent.getParcelableArrayListExtra(Constant.TEMPLATE_CLIP_LIST);
                    this.mTemplateId = intent.getStringExtra(Constant.TEMPLATE_ID);
                } else {
                    if (i != 1 || (templateClip = (TemplateClip) extras.getParcelable(Constant.TEMPLATE_CLIP)) == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList(1);
                    this.mClipList = arrayList;
                    arrayList.add(templateClip);
                }
            }
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initListener() {
        super.initListener();
        ExtendedKt.clickWithTrigger$default(getMBinding().includeTitle.icBaseBack, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MaterialSelectActivity.initListener$lambda$10(this.f$0, (AppCompatImageView) obj);
            }
        }, 1, null);
        ExtendedKt.clickWithTrigger$default(getMBinding().constraintLayoutClipLayout, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MaterialSelectActivity.initListener$lambda$11((ConstraintLayout) obj);
            }
        }, 1, null);
        ExtendedKt.clickWithTrigger$default(getMBinding().textNext, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MaterialSelectActivity.initListener$lambda$13(this.f$0, (DynamicSizingTextView) obj);
            }
        }, 1, null);
        getMSelectedAdapter().setOnItemClick(new Function2() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MaterialSelectActivity.initListener$lambda$14(this.f$0, (TemplateClip) obj, ((Integer) obj2).intValue());
            }
        });
        getMSelectedAdapter().setOnDeleteClipListener(new Function2() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MaterialSelectActivity.initListener$lambda$18(this.f$0, (TemplateClip) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initView() {
        final ActivityTemplateMaterialBinding activityTemplateMaterialBinding = (ActivityTemplateMaterialBinding) getMBinding();
        ((ActivityTemplateMaterialBinding) getMBinding()).includeTitle.tvBaseTitle.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateSelectContentTitle());
        final ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateTabAllText(), getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateTabVideoText(), getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateTabPhotoText());
        this.mFragmentList.clear();
        ArrayList<MediaFragment> arrayList = this.mFragmentList;
        MediaFragment.Companion companion = MediaFragment.INSTANCE;
        arrayList.add(companion.create(0, this.mMediaListener, this.mType));
        this.mFragmentList.add(companion.create(1, this.mMediaListener, this.mType));
        this.mFragmentList.add(companion.create(2, this.mMediaListener, this.mType));
        activityTemplateMaterialBinding.viewPager2.setOffscreenPageLimit(arrayListArrayListOf.size());
        ((ActivityTemplateMaterialBinding) getMBinding()).viewPager2.setAdapter(new FragmentStateAdapter() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity$initView$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.this$0);
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int position) {
                Object obj = this.this$0.mFragmentList.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                return (Fragment) obj;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return arrayListArrayListOf.size();
            }
        });
        new TabLayoutMediator(((ActivityTemplateMaterialBinding) getMBinding()).tabLayout, ((ActivityTemplateMaterialBinding) getMBinding()).viewPager2, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity$$ExternalSyntheticLambda6
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                MaterialSelectActivity.initView$lambda$8$lambda$4(arrayListArrayListOf, tab, i);
            }
        }).attach();
        ((ActivityTemplateMaterialBinding) getMBinding()).tabLayout.post(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                MaterialSelectActivity.initView$lambda$8$lambda$6(activityTemplateMaterialBinding, this);
            }
        });
        ((ActivityTemplateMaterialBinding) getMBinding()).tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity$initView$1$4
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            @SensorsDataInstrumented
            public void onTabSelected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                View customView = tab.getCustomView();
                TextView tabTextView = customView instanceof TextView ? (TextView) customView : null;
                if (tabTextView == null && (tabTextView = this.this$0.getTabTextView(tab)) == null) {
                    SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, tab);
                    return;
                }
                Typeface typeface = (Typeface) this.this$0.originalTypefaces.get(Integer.valueOf(tab.getPosition()));
                if (typeface == null) {
                    typeface = tabTextView.getTypeface();
                }
                tabTextView.setTypeface(Typeface.create(typeface, 1));
                SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, tab);
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                View customView = tab.getCustomView();
                TextView tabTextView = customView instanceof TextView ? (TextView) customView : null;
                if (tabTextView == null && (tabTextView = this.this$0.getTabTextView(tab)) == null) {
                    return;
                }
                Typeface typeface = (Typeface) this.this$0.originalTypefaces.get(Integer.valueOf(tab.getPosition()));
                if (typeface != null) {
                    tabTextView.setTypeface(typeface);
                } else {
                    tabTextView.setTypeface(tabTextView.getTypeface(), 0);
                }
            }
        });
        ((ActivityTemplateMaterialBinding) getMBinding()).tabLayout.setSelectedTabIndicatorColor(0);
        ((ActivityTemplateMaterialBinding) getMBinding()).tabLayout.setSelectedTabIndicator(R.drawable.tab_indicator_gradient);
        int i = this.mType;
        if (i == 0 || i == 1) {
            activityTemplateMaterialBinding.recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
            activityTemplateMaterialBinding.recyclerView.addItemDecoration(new LeftHorizontalItemDecoration(ExtendedKt.dpToPx(14)));
            activityTemplateMaterialBinding.recyclerView.setAdapter(getMSelectedAdapter());
            activityTemplateMaterialBinding.textNext.setEnabled(false);
            activityTemplateMaterialBinding.textNext.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateNextButtonText());
            List<TemplateClip> list = this.mClipList;
            if (list == null) {
                return;
            }
            if (list == null || !(!list.isEmpty())) {
                showSelectRatioView();
                dealNextDisplay(true);
                return;
            }
            List<TemplateClip> list2 = this.mClipList;
            if (list2 != null) {
                BaseViewBindingAdapter.updateItemsDiff$default(getMSelectedAdapter(), list2, null, null, 6, null);
            }
            AppCompatTextView appCompatTextView = activityTemplateMaterialBinding.textSelectClipCount;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String videoTemplateSelectXMaterialsText = getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateSelectXMaterialsText();
            Intrinsics.checkNotNull(videoTemplateSelectXMaterialsText);
            List<TemplateClip> list3 = this.mClipList;
            String str = String.format(videoTemplateSelectXMaterialsText, Arrays.copyOf(new Object[]{Integer.valueOf(list3 != null ? list3.size() : 0)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appCompatTextView.setText(str);
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(MaterialSelectActivity.class, this, savedInstanceState, 29);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        this.mFragmentList.clear();
        this.mTemplateId = null;
        this.mTemplate = null;
        Glide.get(VideoTemplateContext.INSTANCE.getInstance().getContext()).clearMemory();
        super.onDestroy();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setMediaSelected(TemplateClip templateClip, MediaData mediaData) {
        Intrinsics.checkNotNullParameter(templateClip, "templateClip");
        Intrinsics.checkNotNullParameter(mediaData, "mediaData");
        templateClip.setMediaType(mediaData.getType());
        dealMediaSelect(mediaData);
        MediaSelectedAdapter mSelectedAdapter = getMSelectedAdapter();
        mSelectedAdapter.setSelected(mediaData);
        if (mSelectedAdapter.getSelectedPosition() != -1) {
            getMBinding().recyclerView.scrollToPosition(mSelectedAdapter.getSelectedPosition());
        } else {
            dealNextDisplay(true);
            getMBinding().recyclerView.scrollToPosition(mSelectedAdapter.getItems().size() - 1);
        }
    }

    public final void showSelectRatioView() {
        int assetPackageSupportedAspectRatio = EditorController.INSTANCE.getAssetPackageSupportedAspectRatio(this.mTemplateId, 13);
        Template template = this.mTemplate;
        if (template != null) {
            Integer numValueOf = template != null ? Integer.valueOf(template.getDefaultAspectRatio()) : null;
            if (numValueOf != null && numValueOf.intValue() == assetPackageSupportedAspectRatio) {
                toCutSameEditor(numValueOf.intValue());
            }
        }
    }
}
