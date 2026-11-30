package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.MyplanDetailBannerItemLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.RedeemInfo;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.disney.wdpro.support.qrcode.GlideQRCodeImageGenerator;
import com.disney.wdpro.support.util.SHDRTime;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000fJ \u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0002J\u0018\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0002J\u0018\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0002J\u001a\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000bH\u0002J\"\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010\u000bH\u0002J\u0018\u0010$\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanDetailViewPageAdapter;", "Lcom/disney/wdpro/support/adapter/ViewBindingBaseAdapter;", "Lcom/disney/wdpro/myplanrevamp/model/RedeemInfo;", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailBannerItemLayoutBinding;", "context", "Landroid/content/Context;", "dataList", "", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "dateFormat", "", "time", "Lcom/disney/wdpro/commons/Time;", "onRefreshQrCodeItemClick", "Lkotlin/Function1;", "", "setOnRefreshQrCodeItemClickListener", "listener", "bindData", "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "dynamicQrCodeViewHandle", "showStaticQrCodeView", "showInvalidQrCodeIvImage", "setTextViewContentAndVisibility", "textView", "Landroid/widget/TextView;", "text", "loadImage", "imageView", "Landroid/widget/ImageView;", "placeholder", "imgUrl", "updateTimeTick", "timestamp", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanDetailViewPageAdapter extends ViewBindingBaseAdapter<RedeemInfo, MyplanDetailBannerItemLayoutBinding> {
    private final Context context;
    private final String dateFormat;
    private Function1 onRefreshQrCodeItemClick;
    private final Time time;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailViewPageAdapter$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, MyplanDetailBannerItemLayoutBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailBannerItemLayoutBinding;", 0);
        }

        public final MyplanDetailBannerItemLayoutBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return MyplanDetailBannerItemLayoutBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlanDetailViewPageAdapter(Context context, List<RedeemInfo> dataList) {
        super(context, AnonymousClass1.INSTANCE, dataList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.context = context;
        this.dateFormat = "yyyy/M/d  HH:mm:ss";
        this.time = new SHDRTime(context, TimeZone.getTimeZone("Asia/Shanghai"));
    }

    private final void dynamicQrCodeViewHandle(MyplanDetailBannerItemLayoutBinding binding, final RedeemInfo item) {
        if (item.getCurrentTime() != null) {
            binding.redemptionTimeTick.setVisibility(0);
            MaterialTextView redemptionTimeTick = binding.redemptionTimeTick;
            Intrinsics.checkNotNullExpressionValue(redemptionTimeTick, "redemptionTimeTick");
            Long currentTime = item.getCurrentTime();
            Intrinsics.checkNotNull(currentTime);
            updateTimeTick(redemptionTimeTick, currentTime.longValue());
        } else {
            binding.redemptionTimeTick.setVisibility(8);
        }
        binding.qrCodeCard.setVisibility(0);
        binding.invalidQrCodeIv.setVisibility(8);
        binding.redemptionQrcodeRefreshLayout.setVisibility(item.getShowRefreshLayout() ? 0 : 8);
        binding.qrCodeTagIv.setVisibility(item.getShowRefreshLayout() ? 8 : 0);
        String qrCode = item.getQrCode();
        if (qrCode != null && qrCode.length() != 0) {
            GlideQRCodeImageGenerator glideQRCodeImageGenerator = new GlideQRCodeImageGenerator();
            String qrCode2 = item.getQrCode();
            Intrinsics.checkNotNull(qrCode2);
            binding.qrCodeIv.setImageBitmap(GlideQRCodeImageGenerator.generateQRCodeImage$default(glideQRCodeImageGenerator, qrCode2, null, 2, null));
            ImageView qrCodeTagIv = binding.qrCodeTagIv;
            Intrinsics.checkNotNullExpressionValue(qrCodeTagIv, "qrCodeTagIv");
            loadImage(qrCodeTagIv, R.drawable.dynamic_qrcode_icon, item.getQrCodeTagIcon());
        }
        binding.qrCodeFl.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailViewPageAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanDetailViewPageAdapter.dynamicQrCodeViewHandle$lambda$2$lambda$1(item, this, item, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void dynamicQrCodeViewHandle$lambda$2$lambda$1(RedeemInfo redeemInfo, MyPlanDetailViewPageAdapter myPlanDetailViewPageAdapter, RedeemInfo redeemInfo2, View view) {
        Function1 function1;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (redeemInfo.getShowRefreshLayout() && (function1 = myPlanDetailViewPageAdapter.onRefreshQrCodeItemClick) != null) {
            function1.invoke(redeemInfo2);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void loadImage(ImageView imageView, int placeholder, String imgUrl) {
        RequestOptions requestOptionsPlaceholder = new RequestOptions().placeholder(placeholder);
        Intrinsics.checkNotNullExpressionValue(requestOptionsPlaceholder, "placeholder(...)");
        Glide.with(imageView.getContext()).load(imgUrl).apply((BaseRequestOptions<?>) requestOptionsPlaceholder).into(imageView);
    }

    private final void setTextViewContentAndVisibility(TextView textView, String text) {
        textView.setText(text != null ? text : "");
        textView.setVisibility((text == null || text.length() == 0) ? 8 : 0);
    }

    private final void showInvalidQrCodeIvImage(MyplanDetailBannerItemLayoutBinding binding, RedeemInfo item) {
        binding.qrCodeCard.setVisibility(8);
        ImageView imageView = binding.invalidQrCodeIv;
        String unUsableImage = item.getUnUsableImage();
        imageView.setVisibility((unUsableImage == null || unUsableImage.length() == 0) ? 4 : 0);
        String unUsableImage2 = item.getUnUsableImage();
        if (unUsableImage2 == null || unUsableImage2.length() == 0) {
            return;
        }
        Glide.with(this.context).load(item.getUnUsableImage()).into(binding.invalidQrCodeIv);
    }

    private final void showStaticQrCodeView(MyplanDetailBannerItemLayoutBinding binding, RedeemInfo item) {
        binding.invalidQrCodeIv.setVisibility(8);
        binding.redemptionTimeTick.setVisibility(8);
        binding.redemptionQrcodeRefreshLayout.setVisibility(8);
        binding.qrCodeCard.setVisibility(4);
        binding.qrCodeTagIv.setVisibility(8);
        String qrCodeVid = item.getQrCodeVid();
        if (qrCodeVid == null || qrCodeVid.length() == 0) {
            return;
        }
        GlideQRCodeImageGenerator glideQRCodeImageGenerator = new GlideQRCodeImageGenerator();
        String qrCodeVid2 = item.getQrCodeVid();
        Intrinsics.checkNotNull(qrCodeVid2);
        binding.qrCodeIv.setImageBitmap(GlideQRCodeImageGenerator.generateQRCodeImage$default(glideQRCodeImageGenerator, qrCodeVid2, null, 2, null));
        binding.qrCodeCard.setVisibility(0);
    }

    private final void updateTimeTick(TextView textView, long timestamp) {
        textView.setText(this.time.formatDate(new Date(timestamp), this.dateFormat));
    }

    @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter
    public void bindData(MyplanDetailBannerItemLayoutBinding binding, RedeemInfo item, int position) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        MaterialTextView nameTv = binding.nameTv;
        Intrinsics.checkNotNullExpressionValue(nameTv, "nameTv");
        setTextViewContentAndVisibility(nameTv, item.getNameLabel());
        MaterialTextView countTv = binding.countTv;
        Intrinsics.checkNotNullExpressionValue(countTv, "countTv");
        setTextViewContentAndVisibility(countTv, item.getAvailableNumberLabel());
        MaterialTextView ticketNumberTv = binding.ticketNumberTv;
        Intrinsics.checkNotNullExpressionValue(ticketNumberTv, "ticketNumberTv");
        setTextViewContentAndVisibility(ticketNumberTv, item.getTicketLabel());
        MaterialTextView idNumberTv = binding.idNumberTv;
        Intrinsics.checkNotNullExpressionValue(idNumberTv, "idNumberTv");
        setTextViewContentAndVisibility(idNumberTv, item.getIdNoLabel());
        Boolean usable = item.getUsable();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(usable, bool)) {
            showInvalidQrCodeIvImage(binding, item);
        } else if (Intrinsics.areEqual(item.getQRCodeIsDynamic(), bool)) {
            dynamicQrCodeViewHandle(binding, item);
        } else {
            showStaticQrCodeView(binding, item);
        }
    }

    public final void setOnRefreshQrCodeItemClickListener(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRefreshQrCodeItemClick = listener;
    }
}
